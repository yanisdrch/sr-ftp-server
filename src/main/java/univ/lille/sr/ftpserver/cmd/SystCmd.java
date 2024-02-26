package univ.lille.sr.ftpserver.cmd;

import java.util.List;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

public class SystCmd extends Cmd {

    public static final String UNKNOWN_SYST = "215 UNKOWNN OS NAME";

    public SystCmd(List<String> args) {
        super(args);
    }

    public void execute(CmdContext context) {
        String osName = System.getProperty("os.name");
        String response;
        
        if (osName == null) {
            response = UNKNOWN_SYST;
        }
        else {
            response = "215 " + osName;
        }
        context.getClient().send(response);
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }

    @Override
    public String toString() {
        return "SystCmd";
    }
}
