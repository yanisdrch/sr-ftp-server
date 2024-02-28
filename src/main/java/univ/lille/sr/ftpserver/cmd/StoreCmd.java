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
