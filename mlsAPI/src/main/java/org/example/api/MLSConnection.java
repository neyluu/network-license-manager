package org.example.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.dto.Request;
import org.example.dto.Response;
import org.example.logs.Logs;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.*;

public class MLSConnection
{
    private String ip;
    private int port;

    private String licenceUserName;
    private String licenceKey;

    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

    private volatile ScheduledExecutorService scheduler;

    private volatile Response token;
    private volatile ScheduledFuture<?> refreshTask;
    private volatile boolean stopped = false;
    private Logs logs = null;

    public void setLogs(Logs logs)
    {
        this.logs = logs;
    }

    public synchronized void start(String ip, int port)
    {
        this.ip = ip;
        this.port = port;

        this.stopped = false;

        if(scheduler == null || scheduler.isShutdown() || scheduler.isTerminated())
        {
            scheduler = Executors.newSingleThreadScheduledExecutor();
        }
    }

    public void setLicence(String licenceUserName, String licenceKey)
    {
        this.licenceUserName = licenceUserName;
        this.licenceKey = licenceKey;
    }

    public Response getLicenceToken()
    {
        try
        {
            if(isTokenValid()) return token;

            Response newToken = fetchToken();
            token = newToken;

            if(newToken == null || !newToken.licence())
            {
                cancelRefresh();
                return token;
            }

            scheduleRefresh(newToken);

            return token;
        }
        catch (Exception e)
        {
            token = new Response(
                    licenceUserName,
                    false,
                    null,
                    "MLS connection error: " + e.getMessage()
            );

            cancelRefresh();

            return token;
        }
    }

    private Response fetchToken() throws IOException
    {
        try (
            Socket socket = new Socket(ip, port);
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8))
        )
        {
            Request request = new Request(licenceUserName, licenceKey);
            String json = mapper.writeValueAsString(request);

            writer.write(json);
            writer.newLine();
            writer.flush();

            String responseRaw = reader.readLine();

            Response token = mapper.readValue(responseRaw, Response.class);
            if(logs != null) logs.add("API: " + token.toString());

            return token;
        }
    }

    private boolean isTokenValid()
    {
        if(token == null) return false;
        if(!token.licence()) return false;
        if(token.licence() && token.expired() == null) return true;
        if(token.expired() == null) return false;

        return Instant.now().isBefore(token.expired());
    }

    private void scheduleRefresh(Response token)
    {
        if(stopped) return;
        if(scheduler.isShutdown() || scheduler.isTerminated()) return;

        cancelRefresh();

        if(token.expired() == null) return;

        long ttl = Duration.between(Instant.now(), token.expired()).toSeconds();
        long delay = Math.max(1, ttl);

        try
        {
            refreshTask = scheduler.schedule(this::safeRefresh, delay, TimeUnit.SECONDS);
        }
        catch (RejectedExecutionException _) {}
    }

    private void safeRefresh()
    {
        if(stopped) return;

        try
        {
            Response newToken = fetchToken();

            if (newToken == null || !newToken.licence())
            {
                token = newToken;
                cancelRefresh();
                return;
            }

            token = newToken;
            scheduleRefresh(newToken);
        }
        catch (Exception e)
        {
            token = new Response(
                    licenceUserName,
                    false,
                    null,
                    "Refresh failed: " + e.getMessage()
            );

            cancelRefresh();
        }
    }

    private void cancelRefresh()
    {
        if(refreshTask != null)
        {
            refreshTask.cancel(false);
            refreshTask = null;
        }
    }

    public void stop()
    {
        stopped = true;

        cancelRefresh();
        token = null;

        if(scheduler != null)
        {
            scheduler.shutdownNow();
            scheduler = null;
        }
    }
}