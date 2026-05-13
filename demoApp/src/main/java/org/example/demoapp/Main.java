package org.example.demoapp;


import org.example.api.MLSConnection;
import org.example.dto.Request;
import org.example.dto.Response;

import java.io.IOException;

public class Main
{
    private MLSConnection mlsConnection = new MLSConnection();

    private final Request validRequest = new Request(
        "Dawid",
        "CA7976F952D10E93D0A3AA9DD38E8CB5"
    );

    private final Request invalidRequest = new Request(
        "Dawid",
        "CA7976F952D10E93D0A3AA9DD38E8CBX"
    );

    private void start()
    {
        mlsConnection.start("localhost", 1234);
        mlsConnection.setLicence(validRequest.licenceUserName(), validRequest.licenceKey());
//        mlsConnection.setLicence(invalidRequest.licenceUserName(), invalidRequest.licenceKey());

        try
        {
            Response response = mlsConnection.getLicenceToken();
            IO.println(response);
        }
        catch (IOException e)
        {
            IO.println("Getting token error: " + e.getMessage());
        }
    }

    static void main()
    {
        Main main = new Main();
        main.start();
    }
}
