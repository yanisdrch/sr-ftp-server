package univ.lille.sr.ftpserver.cmd;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.io.FileOutputStream;

import univ.lille.sr.ftpserver.auth.AuthState;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class StoreCmd extends Cmd {
    public static final String STOR_START = "150 File status okay; about to open data connection.";
    public static final String STOR_COMPLETE = "226 Transfer complete.";
    public static final String FAILED = "Failed to store file";

    private String path;

    public StoreCmd(List<String> args) {
        super(args);
        this.path = args.get(0);
    }

    public void execute(CmdContext context) {
        Client con = context.getClient();

        try {
            if (con.getAuthState() == AuthState.AUTHENTICATED) {
                String filename =this.path;

                con.send(StoreCmd.STOR_START);

                con.sendFile(filename, con.getDataSocket().getOutputStream());

                con.closeServerDataSocket();
                

                con.send(StoreCmd.STOR_COMPLETE);
            }
            else {
                con.send(StoreCmd.FAILED);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }

    @Override
    public String toString() {
        return "StorCmd [args=" + args + "]";
    }

    public String getPath() {
        return this.path;
    }
}