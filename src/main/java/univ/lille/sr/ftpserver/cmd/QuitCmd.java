package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class QuitCmd extends Cmd{

    public QuitCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        context.getClient().send("TODO: Implement QuitCmd");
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
