package univ.lille.sr.ftpserver.data;

import univ.lille.sr.ftpserver.cmd.PasvCmd;
import univ.lille.sr.ftpserver.context.CmdContext;

import java.io.IOException;
import java.net.Socket;

public class DataModSend extends ADataMod{
    @Override
    public void processExecution(Socket socket, PasvCmd cmd, CmdContext context) throws IOException {
        cmd.processExecution(this,socket, context);
    }
}
