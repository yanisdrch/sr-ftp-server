package univ.lille.sr.ftpserver.cmd;

import java.util.List;

public class UnknownCmd extends Cmd{
    public UnknownCmd(List<String> args) {
        super(args);
    }

    @Override
    public void accept(CmdHandler handler) {
        handler.execute(this);
    }

    @Override
    public String toString() {
        return "UnknownCmd";
    }
}
