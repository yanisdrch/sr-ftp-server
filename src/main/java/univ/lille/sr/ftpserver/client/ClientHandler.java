package univ.lille.sr.ftpserver.client;

import univ.lille.sr.ftpserver.cmd.*;
import univ.lille.sr.ftpserver.context.CmdContext;
import univ.lille.sr.ftpserver.context.CmdContextBuilder;
import univ.lille.sr.ftpserver.data.DataHandler;
import univ.lille.sr.ftpserver.parsing.MessageParser;
import univ.lille.sr.ftpserver.server.MainServer;

import java.io.IOException;

public class ClientHandler extends Thread{
    private final MainServer server;
    private final Client client;
    private final String rootPath;
    private String currentPath;
    private final DataHandler dataHandler;
    private String filePath;

    public ClientHandler(MainServer server, Client client, String rootPath){
        this.server = server;
        this.client = client;
        this.rootPath = rootPath;
        this.currentPath = "/";
        this.dataHandler = new DataHandler();
        this.filePath = null;
    }

    @Override
    public void run() {
        String input;
        System.out.println(this.rootPath);
        MessageParser parser = new MessageParser();
        try {
            while ((input = this.client.receive()) != null) {
                Cmd cmd = parser.parserCmd(input);
                CmdContext context = cmd.getCmdContext(this);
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

    public void setCurrentPath(String currentPath) {
        this.currentPath = currentPath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public CmdContext createCurrrentCmdContext(UserCmd userCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .setUserAuth(this.server.getUserAuth())
                .build();
    }

    public CmdContext createCurrentCmdContext(StoreCmd storeCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .setDataHandler(this.dataHandler)
                .setRootPath(this.rootPath)
                .setCurrentPath(this.currentPath)
                .build();
    }

    public CmdContext createCurrrentCmdContext(PasswordCmd passwordCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .setUserAuth(this.server.getUserAuth())
                .build();
    }

    public CmdContext createCurrrentCmdContext(UnknownCmd uCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .build();
    }

    public CmdContext createCurrrentCmdContext(PasvCmd pasvCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .setDataHandler(this.dataHandler)
                .setFilePath(this.filePath)
                .build();
    }

    public CmdContext createCurrrentCmdContext(ListCmd listCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .setRootPath(this.rootPath)
                .setDataHandler(this.dataHandler)
                .build();
    }

    public CmdContext createCurrrentCmdContext(QuitCmd userCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .build();
    }

    public CmdContext createCurrrentCmdContext(PwdCmd pwdCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .setRootPath(this.rootPath)
                .setCurrentPath(this.currentPath)
                .build();
    }

    public CmdContext createCurrrentCmdContext(SystCmd listCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .build();
    }

    public CmdContext createCurrrentCmdContext(CdupCmd cdupCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .setCurrentPath(this.currentPath)
                .setClientHandler(this)
                .build();
    }

    public CmdContext createCurrrentCmdContext(CwdCmd cwdCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .setRootPath(this.rootPath)
                .setCurrentPath(this.currentPath)
                .setRootPath(this.rootPath)
                .setClientHandler(this)
                .build();
    }
    
    public CmdContext createCurrrentCmdContext(StoreCmd cdupCmd) {
        return new CmdContextBuilder()
                .setClient(this.client)
                .setCurrentPath(this.currentPath)
                .setRootPath(this.rootPath)
                .setClientHandler(this)
                .build();
    }
}
