package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.context.CmdContext;

public class UserCmd extends Cmd {
    public UserCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        System.out.println("TODO");
    }


    @Override
    public String toString() {
        return "UserCmd [args=" + args + "]";
    }
}
