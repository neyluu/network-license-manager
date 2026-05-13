package org.example.mls.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class MLSServer
{
    private ServerSocket socket;
    private Thread thread;
    private boolean isRunning = false;
    private ClientManager clientManager = new ClientManager();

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
                clientManager.add(incomingSocket);
            }
            catch (IOException e)
            {
                IO.println("Failed to accept socket" + e.getMessage());
            }
        }
    }
}
