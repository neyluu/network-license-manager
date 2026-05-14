package org.example.mls.server;

import org.example.mls.licence.ActiveLicence;
import org.example.mls.logs.Logs;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

public class MLSServer
{
    private ServerSocket socket;
    private Thread thread;
    private boolean isRunning = false;
    private ClientManager clientManager;
    private final Logs logs;

    public MLSServer(Logs logs)
    {
        this.logs = logs;
        clientManager = new ClientManager(logs);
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
        clientManager.close();

        isRunning = false;

        try
        {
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
                clientManager.add(incomingSocket);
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
        return clientManager.getLicenceManager().getLicences();
    }
}
