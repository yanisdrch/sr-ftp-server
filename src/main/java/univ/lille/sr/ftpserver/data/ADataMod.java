package univ.lille.sr.ftpserver.data;

import univ.lille.sr.ftpserver.cmd.PasvCmd;
import univ.lille.sr.ftpserver.context.CmdContext;

import java.io.IOException;
import java.net.Socket;

public abstract class ADataMod {

    public abstract void processExecution(Socket socket, PasvCmd cmd, CmdContext context) throws IOException;
}
