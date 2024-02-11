package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.context.CmdContext;

public class PasswordCmd extends Cmd {
    public PasswordCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        System.out.println("TODO");
    }

    @Override
    public String toString() {
        return "PasswordCmd [args=" + args + "]";
    }

    
    

}
