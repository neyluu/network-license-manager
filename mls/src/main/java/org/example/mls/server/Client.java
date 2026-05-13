package org.example.mls.server;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.dto.Request;
import org.example.dto.Response;
import org.example.mls.licence.ActiveLicence;
import org.example.mls.licence.LicenceManager;
import org.example.mls.utils.MD5LicenceKey;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Client
{
    private final LicenceManager licenceManager;
    private Thread thread;
    private Socket socket;
    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
    private BufferedReader reader;
    private BufferedWriter writer;

    public Client(Socket socket, LicenceManager licenceManager)
    {
        this.socket = socket;
        this.licenceManager = licenceManager;

        try
        {
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
        }
        catch (IOException e)
        {
            IO.println(e.getMessage());
            return;
        }

        thread = new Thread(this::start);
        thread.start();
    }

    private void start()
    {
        try
        {
            String requestRaw = reader.readLine();
            Request request = mapper.readValue(requestRaw, Request.class);
            IO.println("req" + requestRaw);

            String key = MD5LicenceKey.generate(request.licenceUserName());
            if(! key.equals(request.licenceKey()))
            {
                sendResponse(new Response(
                        request.licenceUserName(),
                        false,
                        null,
                        "Invalid licence key!"
                ));

                return;
            }

            IO.println(request.licenceUserName());

            ActiveLicence licence = licenceManager.tryAcquire(request.licenceUserName());
            IO.println(licence);

            if(licence == null)
            {
                sendResponse(new Response(
                        request.licenceUserName(),
                        false,
                        null,
                        "Licence is already in use!"
                ));

                return;
            }

            sendResponse(new Response(
                    request.licenceUserName(),
                    true,
                    licence.getExpiry(),
                    null
            ));

            IO.println("end");
        }
        catch(IOException e)
        {
            IO.println(e.getMessage());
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
