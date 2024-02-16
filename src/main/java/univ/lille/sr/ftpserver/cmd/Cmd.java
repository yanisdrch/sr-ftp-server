package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public abstract class Cmd {
    protected List<String> args;
    public Cmd(List<String> args) {
        this.args = args;
    }

    public abstract String toString();

    public abstract void execute(CmdContext context);

    public abstract CmdContext getCmdContext(ClientHandler clientHandler);
}
