package univ.lille.sr.ftpserver.cmd;

import java.util.List;

public abstract class Cmd {
    protected List<String> args;
    public Cmd(List<String> args) {
        this.args = args;
    }

    public abstract void accept(CmdHandler handler);

    public abstract String toString();
}
