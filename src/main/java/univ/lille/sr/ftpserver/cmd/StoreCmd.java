package univ.lille.sr.ftpserver.cmd;

import java.io.IOException;
import java.util.List;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class StoreCmd extends Cmd{

    public static final String TODO = "TODO";

    public StoreCmd(List<String> args) {
        super(args);
    }

public void execute(CmdContext context) {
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
