package org.example.mls.server;

import org.example.mls.licence.LicenceManager;
import org.example.mls.licence.LicenceReader;
import org.example.mls.logs.Logs;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ClientManager
{
    private final List<Client> clients = new ArrayList<>();
    private final LicenceManager licenceManager;
    private final Logs logs;

    public ClientManager(Logs logs)
    {
        this.logs = logs;

        LicenceReader licenceReader = new LicenceReader();
        try
        {
            licenceReader.load();
        }
        catch (IOException e)
        {
            logs.add("Failed to load licences: " + e.getMessage());
        }

        licenceManager = new LicenceManager(licenceReader.getActiveLicences());
    }

    public void add(Socket socket)
    {
        logs.add("New client accepted");

        Client client = new Client(socket, licenceManager, logs);
        clients.add(client);
    }

    public LicenceManager getLicenceManager()
    {
        return licenceManager;
    }

    public void close()
    {
        licenceManager.close();
        clients.forEach(Client::close);
    }
}
