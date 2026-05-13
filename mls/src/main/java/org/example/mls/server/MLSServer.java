package org.example.mls.server;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.dto.Request;
import org.example.dto.Response;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.time.Instant;

public class MLSServer
{
    private ServerSocket socket;
    private Thread thread;
    private boolean isRunning = false;

    public void start(int port) throws IOException
    {
        socket = new ServerSocket(port);

        isRunning = true;

        IO.println("STARTED");

        thread = new Thread(this::run);
        thread.start();
    }

    public void stop()
    {

    }

    private void run()
    {
        while(isRunning)
        {
            try
            {
                Socket incomingSocket = socket.accept();

                BufferedReader reader = new BufferedReader(new InputStreamReader(incomingSocket.getInputStream(), StandardCharsets.UTF_8));
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(incomingSocket.getOutputStream(), StandardCharsets.UTF_8));

                final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

                String requestRaw = reader.readLine();
                Request request = mapper.readValue(requestRaw, Request.class);
                IO.println(request);

                Response response = new Response(
                    request.licenceUserName(),
                    true,
                    Instant.now(),
                    "Test"
                );
                String responseJson = mapper.writeValueAsString(response);
                writer.write(responseJson);
                writer.newLine();
                writer.flush();
            }
            catch (IOException e)
            {
                IO.println("Failed to accept socket" + e.getMessage());
            }
        }
    }
}
