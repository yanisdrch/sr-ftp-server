package univ.lille.sr.ftpserver.cmd;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.SocketTimeoutException;
import java.util.List;
import java.net.Socket;


import univ.lille.sr.ftpserver.auth.AuthState;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;


public class PasvCmd extends Cmd {
    public static final String PASV_TIMEOUT = "Timeout occurred while waiting for client connection.";
    public static final String ENTERING_PASV = "227 Entering Passive Mode";
    public static final String NOT_AUTHENTICATED = "530 Not logged in.";
    public PasvCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        Client con = context.getClient();
        
        try {
            if (con.getAuthState() == AuthState.AUTHENTICATED) {
                con.setServerDataSocket(new ServerSocket(0));
                int port = con.getServerDataSocket().getLocalPort();
                String ipAddress = con.getServerDataSocket().getInetAddress().getHostAddress();
                con.send(PasvCmd.ENTERING_PASV + " (" + ipAddress.replace('.', ',') + "," + (port >> 8) + "," + (port & 0xff) + ")");
                
                con.getServerDataSocket().setSoTimeout(60000);
                Socket dataSocket = con.getServerDataSocket().accept();
                con.setDataSocket(dataSocket);
            }
            else {
                con.send(PasvCmd.NOT_AUTHENTICATED);
            }

        } catch (SocketTimeoutException e) {
            con.send(PasvCmd.PASV_TIMEOUT);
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
        return "PasvCmd [args=" + args + "]";
    }
}
