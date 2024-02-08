package univ.lille.sr.ftpserver.client;

import univ.lille.sr.ftpserver.server.MainServer;

import java.io.IOException;

public class ClientHandler extends Thread{
    private final MainServer server;
    private final Client client;

    public ClientHandler(MainServer server, Client client){
        this.server = server;
        this.client = client;
    }

    @Override
    public void run() {
        String input;
        try {
            while ((input = this.client.receive()) != null) {
                // treat the message etc...
                System.out.println(input);
                this.client.send("Yup");
            }
        }catch (IOException e){
            System.out.println("IO Error: " + e.getMessage());
        }finally {
            this.client.close();
            this.server.remove(this);
        }
    }

    public void send(String welcomeToTheServer) {
        this.client.send(welcomeToTheServer);
    }

    public void close() {
        this.client.close();
    }
}
