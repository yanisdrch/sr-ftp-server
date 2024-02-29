package univ.lille.sr.ftpserver.cmd;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class StoreCmd extends Cmd{

    public static final String COMMAND_OK = "200 Command okay.";

    public StoreCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        String filename = args.get(0); // Get the filename from the arguments
        String fullPath = context.getCurrentPath() + filename;
        context.getClientHandler().setFilePath(fullPath);
        context.getClient().send(COMMAND_OK);

        // Read the file data and store it in the context
        try (InputStream in = context.getClient().getDataSocket().getInputStream()) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            context.setFileData(out.toByteArray());
        } catch (IOException e) {
            // handle exception
        }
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

    public static final String COMMAND_OK = "200 Command okay.";

    public StoreCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        String filename = args.get(0); // Get the filename from the arguments
        String fullPath = context.getCurrentPath() + filename;
        context.getClientHandler().setFilePath(fullPath);
        context.getClient().send(COMMAND_OK);

        // Read the file data and store it in the context
        try (InputStream in = context.getClient().getDataSocket().getInputStream()) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            //ByteArrayOutputStream out = new ByteArrayOutputStream();
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            context.setFileData(out.toByteArray());
        } catch (IOException e) {
            // handle exception
        }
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
