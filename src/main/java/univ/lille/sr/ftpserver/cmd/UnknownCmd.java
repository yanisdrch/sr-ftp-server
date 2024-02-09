package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.context.CmdContext;

public class UnknownCmd extends Cmd{
    public UnknownCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        System.out.println("TODO");
    }

    @Override
    public String toString() {
        return "UnknownCmd";
    }
}
