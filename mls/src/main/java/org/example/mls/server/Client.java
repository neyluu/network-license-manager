package org.example.mls.server;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.dto.Request;
import org.example.dto.Response;
import org.example.mls.licence.LicenceManager;
import org.example.mls.licence.LicenceResult;
import org.example.mls.logs.Logs;
import org.example.mls.utils.MD5LicenceKey;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Client
{
    private final LicenceManager licenceManager;
    private final Logs logs;
    private Thread thread;
    private Socket socket;
    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
    private BufferedReader reader;
    private BufferedWriter writer;

    public Client(Socket socket, LicenceManager licenceManager, Logs logs)
    {
        this.socket = socket;
        this.licenceManager = licenceManager;
        this.logs = logs;

        try
        {
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
        }
        catch (IOException e)
        {
            logs.add("Failed to initialize client: " + e.getMessage());
            return;
        }

        thread = new Thread(this::start);
        thread.start();
    }

    public void close()
    {
        try
        {
            if(socket != null && !socket.isClosed())
            {
                socket.close();
            }
        }
        catch (IOException e)
        {
            logs.add("Closing client failed " + e.getMessage());
        }
    }

    private void start()
    {
        try
        {
            String requestRaw = reader.readLine();
            Request request = mapper.readValue(requestRaw, Request.class);

            String key = MD5LicenceKey.generate(request.licenceUserName());
            if(! key.equals(request.licenceKey()))
            {
                sendResponse(new Response(
                        request.licenceUserName(),
                        false,
                        null,
                        "Invalid licence key!"
                ));

                logs.add("Licence denied: invalid licence key");

                return;
            }

            LicenceResult licence = licenceManager.tryAcquire(request.licenceUserName());

            if(licence.getStatus() != LicenceResult.Status.OK)
            {
                sendResponse(new Response(
                        request.licenceUserName(),
                        false,
                        null,
                        licence.getMessage()
                ));

                logs.add("Licence denied: " + licence.getMessage());

                return;
            }

            sendResponse(new Response(
                    request.licenceUserName(),
                    true,
                    licence.getLicence().getExpiry(),
                    null
            ));

            logs.add("Licence accepted");
        }
        catch(IOException e)
        {
            logs.add("Connection error: " + e.getMessage());
        }
        finally {
            close();
        }
    }

    private void sendResponse(Response response) throws IOException
    {
        String responseJson = mapper.writeValueAsString(response);
        writer.write(responseJson);
        writer.newLine();
        writer.flush();
    }
}
