package org.example.demoapp;


import org.example.api.MLSConnection;
import org.example.dto.Request;
import org.example.dto.Response;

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

    private final Request adminRequest = new Request(
            "Admin",
            "E3AFED0047B08059D0FADA10F400C1E5"
    );

    private void start()
    {
        mlsConnection.start("localhost", 1234);
//        mlsConnection.setLicence(validRequest.licenceUserName(), validRequest.licenceKey());
//        mlsConnection.setLicence(invalidRequest.licenceUserName(), invalidRequest.licenceKey());
        mlsConnection.setLicence(adminRequest.licenceUserName(), adminRequest.licenceKey());

        Response response = mlsConnection.getLicenceToken();
        IO.println(response);
    }

    static void main()
    {
        Main main = new Main();
        main.start();
    }
}
