package univ.lille.sr.ftpserver.cmd;

import java.util.List;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;
import univ.lille.sr.ftpserver.data.DataHandler;
import univ.lille.sr.ftpserver.data.DataModReceive;
 
public class StoreCmd extends Cmd{

    public static final String COMMAND_OK = "200 Command okay.";

    public StoreCmd(List<String> args) {
        super(args);
    }

    @Override
    public void execute(CmdContext context) {
        DataHandler dh = context.getDataHandler();
        if (!args.isEmpty()) {
            context.getClient().setFilePath(args.get(0));
            dh.setFileNamePathToReceive(args.get(0));
            dh.setDataMod(new DataModReceive());  
            context.getClient().send("200 Command STOR okay, ready to receive " + args.get(0));
        } else {
            context.getClient().send("501 Syntax error in parameters or arguments.");
        }
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    } 

    @Override
    public String toString() {
        return "StoreCmd";
    }
}
