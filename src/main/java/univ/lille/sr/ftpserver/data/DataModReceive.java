package univ.lille.sr.ftpserver.data;

import univ.lille.sr.ftpserver.cmd.PasvCmd;
import univ.lille.sr.ftpserver.context.CmdContext;

import java.net.Socket;

public class DataModReceive extends ADataMod{
    @Override
    public void processExecution(Socket socket, PasvCmd cmd, CmdContext context) {
        cmd.processExecution(this,socket, context);
    }
}
