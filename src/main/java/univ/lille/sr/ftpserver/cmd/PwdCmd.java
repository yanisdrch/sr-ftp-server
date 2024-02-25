package univ.lille.sr.ftpserver.cmd;

import univ.lille.sr.ftpserver.auth.AuthState;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

import java.util.List;

public class PwdCmd extends Cmd{

    public PwdCmd(List<String> args) {
        super(args);
    }

    @Override
    public String toString() {
        return "PwdCmd{}";
    }

    @Override
    public void execute(CmdContext context) {
        Client client = context.getClient();
        if (client.getAuthState() != AuthState.AUTHENTICATED) {
            client.send("530 Not logged in.");
        }else{
            client.send("257 \"" + context.getCurrentPath() + "\" is the current directory");
        }
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }
}
