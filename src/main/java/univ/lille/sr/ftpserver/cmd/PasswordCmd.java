package univ.lille.sr.ftpserver.cmd;

import java.util.List;

public class PasswordCmd extends Cmd {
    public PasswordCmd(List<String> args) {
        super(args);
    }

    @Override
    public String toString() {
        return "PasswordCmd [args=" + args + "]";
    }

}
