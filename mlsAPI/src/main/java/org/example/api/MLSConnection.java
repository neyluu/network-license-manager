package org.example.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.dto.Request;
import org.example.dto.Response;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class MLSConnection
{
    private String ip;
    private int port;

    private String licenceUserName;
    private String licenceKey;

    private Socket socket;

    public void start(String ip, int port)
    {
        this.ip = ip;
        this.port = port;
    }

    public void setLicence(String licenceUserName, String licenceKey)
    {
        this.licenceUserName = licenceUserName;
        this.licenceKey = licenceKey;
    }

    public Response getLicenceToken() throws IOException
    {
        socket = new Socket(ip, port);

        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));

        final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
        String json = mapper.writeValueAsString(new Request(licenceUserName, licenceKey));
        IO.println("API json" + json);

        writer.write(json);
        writer.newLine();
        writer.flush();

        String responseRaw = reader.readLine();
        Response response = mapper.readValue(responseRaw, Response.class);

        IO.println("API response" + response);

        return response;
    }

    public void stop()
    {

    }
}
