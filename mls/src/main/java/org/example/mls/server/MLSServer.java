package org.example.mls.server;

import org.example.mls.licence.ActiveLicence;
import org.example.mls.licence.LicenceManager;
import org.example.mls.licence.LicenceReader;
import org.example.logs.Logs;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class MLSServer
{
    private boolean isRunning = false;

    private ServerSocket socket;
    private Thread thread;

    private final LicenceManager licenceManager;
    private final Logs logs;
    private final List<Client> clients = new ArrayList<>();

    public MLSServer(Logs logs)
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

    public void start(int port) throws IOException
    {
        socket = new ServerSocket(port);

        isRunning = true;

        thread = new Thread(this::run);
        thread.start();
    }

    public void close()
    {
        isRunning = false;

        try
        {
            clients.forEach(Client::close);

            if (socket != null && !socket.isClosed())
            {
                socket.close();
            }

            if (thread != null)
            {
                thread.join();
            }
        }
        catch (Exception e)
        {
            logs.add("Failed to close server " + e.getMessage());
        }

        logs.add("Server closed");
    }

    private void run()
    {
        logs.add("Server started");
        while(isRunning)
        {
            try
            {
                Socket incomingSocket = socket.accept();

                logs.add("New client accepted");

                Client client = new Client(incomingSocket, licenceManager, logs);
                clients.add(client);
            }
            catch (IOException e)
            {
                if(!isRunning) return;

                logs.add("Failed to accept socket: " + e.getMessage());
            }
        }
    }

    public List<ActiveLicence> getLicences()
    {
        return licenceManager.getLicences();
    }
}
