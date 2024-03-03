package univ.lille.sr.ftpserver.cmd;

import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.List;
import java.io.FileInputStream;

import univ.lille.sr.ftpserver.auth.AuthState;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;
import univ.lille.sr.ftpserver.data.DataModList;
import univ.lille.sr.ftpserver.data.DataModReceive;
import univ.lille.sr.ftpserver.data.DataModSend;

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
                Socket s = serverSocket.accept();
                context.getDataHandler().getDataMod().processExecution(s, this, context);
                s.close();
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

    public void processExecution(DataModList mod, Socket socket, CmdContext context) throws IOException {
        new DataOutputStream(socket.getOutputStream()).write(context.getDataHandler().getDataToSend(),
                0,
                context.getDataHandler().getDataToSend().length);
    }

    public void processExecution(DataModReceive mod, Socket socket, CmdContext context) {
        System.out.println("RECEIVE mod execution");
        File file = new File(context.getDataHandler().getFileNamePathToReceive());
        File parentDir = file.getParentFile();
        if (parentDir != null) {
            parentDir.mkdirs();
        }
        try (InputStream in = new BufferedInputStream(socket.getInputStream());
             FileOutputStream out = new FileOutputStream(file)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            out.flush();
        } catch (IOException e) {
            System.err.println("Error while processing execution: " + e.getMessage());
        }
    }

    public void processExecution(DataModSend mod, Socket socket, CmdContext context) throws IOException {
        System.out.println("SEND mod execution");
        String filePath = context.getDataHandler().getFileNamePathToSend();
        FileInputStream fis = new FileInputStream(filePath);
        BufferedInputStream bis = new BufferedInputStream(fis);
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        byte[] buffer = new byte[8192];
        int bytesRead;
        while ((bytesRead = bis.read(buffer)) != -1) {
            dos.write(buffer, 0, bytesRead);
        }
        dos.flush();
        dos.close();
        bis.close();
        fis.close();
    }
}
