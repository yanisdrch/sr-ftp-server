package univ.lille.sr.ftpserver.cmd;

import java.io.IOException;
import java.util.List;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class QuitCmd extends Cmd{

    public static final String QUITTING = "221 Service closing control connection.";

    public QuitCmd(List<String> args) {
        super(args);
    }

public void execute(CmdContext context) {
        context.getClient().send(QUITTING);
        context.getClient().close();
}

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }

    @Override
    public String toString() {
        return "QuitCmd";
    }
}
