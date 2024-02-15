package univ.lille.sr.ftpserver.server;

import univ.lille.sr.ftpserver.auth.UserAuth;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.context.CmdContext;

import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class MainServer {
    private ServerSocket server;
    private List<ClientHandler> clients;
    private UserAuth userAuth;
    private String path;

    public MainServer(int port) {
        try {
            this.server = new ServerSocket(port);
            this.clients = new ArrayList<>();
            this.userAuth = new UserAuth("Anonymous", "Anonymous");
            this.path = new File(".").getAbsolutePath();
        } catch (IOException e) {
            System.out.println("Error creating server socket");
        }
    }

    public void start() {
        System.out.println("Server started");
        while (true){
            try {
                Socket socket = server.accept();
                ClientHandler clientHandler = new ClientHandler(this,new Client(socket),this.path);
                clientHandler.send("Welcome to the server");
                this.clients.add(clientHandler);
                clientHandler.start();
            } catch (IOException e) {
                System.out.println("Error accepting client");
            }
        }
    }

    public void remove(ClientHandler goneClient) {
        this.clients.remove(goneClient);
        System.out.println(this.clients.size() + " clients remaining");
    }

    public UserAuth getUserAuth() {
        return this.userAuth;
    }
}
