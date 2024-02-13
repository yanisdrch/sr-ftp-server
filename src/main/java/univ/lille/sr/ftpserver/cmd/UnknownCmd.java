package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class UnknownCmd extends Cmd{

    public static final String UNKNOWN_COMMAND = "500 Unknown command.";

    public UnknownCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        context.getClient().send(UNKNOWN_COMMAND);
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }

    @Override
    public String toString() {
        return "UnknownCmd";
    }
}
