package univ.lille.sr.ftpserver.client;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.context.CmdContext;
import univ.lille.sr.ftpserver.parsing.MessageParser;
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
        MessageParser parser = new MessageParser();
        try {
            while ((input = this.client.receive()) != null) {
                Cmd cmd = parser.parserCmd(input);
                this.send(cmd.toString());
                // LE CONTEXTE A REFAIRE/REPLACER
                CmdContext context = new CmdContext();
                cmd.execute(context);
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
