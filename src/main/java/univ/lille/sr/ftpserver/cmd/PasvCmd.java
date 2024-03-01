package univ.lille.sr.ftpserver.cmd;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.List;

import univ.lille.sr.ftpserver.auth.AuthState;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;


public class PasvCmd extends Cmd {
    public static final String PASV_TIMEOUT = "Timeout occurred while waiting for client connection.";
    public static final String ENTERING_PASV = "227 Entering Passive Mode";
    public static final String NOT_AUTHENTICATED = "530 Not logged in.";
    public static final String IO_ERROR = "IO error: ";

    public PasvCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        Client con = context.getClient();
    
        try {
            if (con.getAuthState() == AuthState.AUTHENTICATED) {
                ServerSocket serverSocket = new ServerSocket(0);
                int port = serverSocket.getLocalPort();
                String ipAddress = serverSocket.getInetAddress().getHostAddress();
                con.send(PasvCmd.ENTERING_PASV + " (" + ipAddress.replace('.', ',') + "," + (port >> 8) + "," + (port & 0xff) + ")");
    
                serverSocket.setSoTimeout(60000);
                Socket dataSocket = serverSocket.accept();
                con.setDataSocket(dataSocket);
    
                // If filePath is not null, read the file data from the dataSocket
                if (con.getFilePath() != null) {
                    InputStream in = new BufferedInputStream(dataSocket.getInputStream());
                    FileOutputStream out = new FileOutputStream(con.getFilePath());
                    byte[] buffer = new byte[1024];
                    int bytesRead;
                    while ((bytesRead = in.read(buffer)) != -1) {
                        out.write(buffer, 0, bytesRead);
                    }
                    out.close();
    
                    // Set filePath to null after successfully storing the file
                    con.setFilePath(null);
                }
    
                dataSocket.close();
                serverSocket.close();
            }
            else {
                con.send(PasvCmd.NOT_AUTHENTICATED);
            }
    
        } catch (SocketTimeoutException e) {
            con.send(PasvCmd.PASV_TIMEOUT);
        } catch (IOException e) {
            con.send(IO_ERROR + e.getMessage());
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
