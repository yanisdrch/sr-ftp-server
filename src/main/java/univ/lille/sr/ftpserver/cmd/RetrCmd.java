package univ.lille.sr.ftpserver.cmd;

import univ.lille.sr.ftpserver.auth.AuthState;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;
import univ.lille.sr.ftpserver.data.DataHandler;
import univ.lille.sr.ftpserver.data.DataModSend;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


public class RetrCmd extends Cmd {

    public static final String STATUS_OKAY_ABOUT_TO_OPEN_DATA_CONNECTION = "150 File status okay; about to open data connection.";
    public static final String ERROR_IN_PARAMETERS_OR_ARGUMENTS = "501 Syntax error in parameters or arguments.";
    public static final String NOT_LOGGED_IN = "530 Not logged in.";
    public static final String FILE_NOT_FOUND = "550 File not found.";

    public RetrCmd(List<String> args) {
        super(args);
    }

    @Override
    public String toString() {
        return "RetrCmd[args=" + args + "]";
    }

    @Override
    public void execute(CmdContext context) {
        DataHandler dh = context.getDataHandler();
        Client client = context.getClient();
        if (client.getAuthState() == AuthState.AUTHENTICATED) {
            if (args.size() != 1) {
                client.send(ERROR_IN_PARAMETERS_OR_ARGUMENTS);
            }else {
                String filePathStr = this.getFilePath(context, args.get(0));
                Path filePath = Paths.get(filePathStr);
                if (Files.exists(filePath) && Files.isRegularFile(filePath)) {
                    dh.setFileNamePathToSend(args.get(0));
                    dh.setDataMod(new DataModSend());
                    client.send(STATUS_OKAY_ABOUT_TO_OPEN_DATA_CONNECTION);
                }else {
                    client.send(FILE_NOT_FOUND);
                }
            }
        }else {
            client.send(NOT_LOGGED_IN);
        }
    }

    private String getFilePath(CmdContext context, String fileName) {
        StringBuilder sb = new StringBuilder();
        String formatCurrentPath = context.getCurrentPath().replace('/',File.separatorChar);
        sb.append(context.getRootPath());
        sb.append(formatCurrentPath);
        if (!formatCurrentPath.endsWith(String.valueOf(File.separatorChar))) {
            sb.append(File.separatorChar);
        }
        sb.append(fileName);
        return sb.toString();
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }
}
