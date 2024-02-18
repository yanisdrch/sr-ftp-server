package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.PasswordCmd;
import univ.lille.sr.ftpserver.cmd.PasvCmd;


import java.util.List;

public class PasvTracer implements ITracer{
    private final String tracerRegex = "PASV";

    public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
    }

    public Cmd produceCmd(String message, List<String> args) {
        return new PasvCmd(args);
    }
}
