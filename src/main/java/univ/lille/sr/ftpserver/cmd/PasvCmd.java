package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class PasvCmd extends Cmd {
    public PasvCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        System.out.println("TODO");
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }

    @Override
    public String toString() {
        return "PasvCmd [args=" + args + "]";
    }

    
    

}
