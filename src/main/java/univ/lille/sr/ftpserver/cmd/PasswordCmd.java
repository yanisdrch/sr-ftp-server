package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.auth.AuthState;
import univ.lille.sr.ftpserver.auth.UserAuth;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class PasswordCmd extends Cmd {
    public static final String INCORRECT_PASSWORD = "530 Incorrect password.";
    public static final String DEFINE_THE_USER_FIRST = "530 Define the user first.";
    public static final String CORRECT_LOGIN = "230 User logged in, proceed.";
    public PasswordCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        UserAuth ua = context.getUserAuth();
        Client con = context.getClient();
        if (con.getAuthState() == AuthState.WAITING_FOR_PASSWORD) {
            if (ua.getPassword().equals(args.get(0))){
                con.setAuthState(con.getAuthState().next());
                con.send(CORRECT_LOGIN);
            }else {
                con.resetAuthState();
                con.send(INCORRECT_PASSWORD);
            }
        } else {
            con.send(DEFINE_THE_USER_FIRST);
        }
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }

    @Override
    public String toString() {
        return "PasswordCmd [args=" + args + "]";
    }
}
