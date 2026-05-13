package org.example.mls.server;

import org.example.mls.licence.LicenceManager;
import org.example.mls.licence.LicenceReader;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ClientManager
{
    private final List<Client> clients = new ArrayList<>();
    private final LicenceManager licenceManager;

    public ClientManager()
    {
        LicenceReader licenceReader = new LicenceReader();
        try
        {
            licenceReader.load();
        }
        catch (IOException e)
        {
            IO.println("Failed to read licences");
        }

        licenceManager = new LicenceManager(licenceReader.getActiveLicences());
    }

    public void add(Socket socket)
    {
        Client client = new Client(socket, licenceManager);
        clients.add(client);
    }
}
