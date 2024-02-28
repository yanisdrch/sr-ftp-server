package univ.lille.sr.ftpserver.cmd;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.List;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class StoreCmd extends Cmd{

    public static final String TODO = "TODO";

    public StoreCmd(List<String> args) {
        super(args);
    }

public void execute(CmdContext context) {
    String filename = args.get(0); // Get the filename from the arguments
    try {
        Socket dataSocket = context.getClient().getDataSocket();
        InputStream in = dataSocket.getInputStream();
        String fullPath = context.getCurrentPath() + "/" + filename;
        BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(fullPath));

        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = in.read(buffer)) != -1) {
            out.write(buffer, 0, bytesRead);
        }

        out.close();
        in.close();
        dataSocket.close();

        context.getClient().send("226 Transfer complete.");
    } catch (IOException e) {
        context.getClient().send("425 Can't open data connection.");
    }
    // TODO
    context.getClient().send(TODO);
}

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }

    @Override
    public String toString() {
        return "StoreCmd";
    }
}
