package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.auth.UserAuth;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class SystCmd extends Cmd {

    public static final String USER_NAME_OKAY_NEED_PASSWORD = "331 User name okay, need password.";
    public static final String USER_DOES_NOT_EXIST = "530 This user does not exist.";

    public SystCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        Client con = context.getClient();
        con.send("TODO: Implement SystCmd");

    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }

    @Override
    public String toString() {
        return "UserCmd [args=" + args + "]";
    }
}
