package univ.lille.sr.ftpserver.cmd;

import univ.lille.sr.ftpserver.auth.AuthState;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

import java.util.Arrays;
import java.util.List;


public class CdupCmd extends Cmd{

    public static final String NOT_LOGGED_IN = "530 Not logged in.";

    public CdupCmd(List<String> args) {
        super(args);
    }

    @Override
    public String toString() {
        return "CdupCmd{}";
    }

    @Override
    public void execute(CmdContext context) {
        Client client = context.getClient();
        if (client.getAuthState() != AuthState.AUTHENTICATED){
            client.send(NOT_LOGGED_IN);
        }else{
            String currentPath = context.getCurrentPath();
            String newPath = removeLast(currentPath);
            context.getClientHandler().setCurrentPath(newPath);
            client.send("250 \""+ newPath +"\" is the current directory.");
        }
    }

    
    public String removeLast(String path) {
        List<String> pathList = Arrays.stream(path.split("/")).filter(s -> !s.isEmpty()).toList();
        if (pathList.size() <= 1) {
            return "/";
        }
        return pathList.subList(0, pathList.size() - 1)
                .stream()
                .reduce("", (a, b) -> a + "/" + b);
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }
}
