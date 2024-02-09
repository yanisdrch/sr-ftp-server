package univ.lille.sr.ftpserver.cmd;

import java.util.List;

public class UserCmd extends Cmd {
    public UserCmd(List<String> args) {
        super(args);
    }

    @Override
    public void accept(CmdHandler handler) {
        handler.execute(this);
    }

    @Override
    public String toString() {
        return "UserCmd [args=" + args + "]";
    }
}
