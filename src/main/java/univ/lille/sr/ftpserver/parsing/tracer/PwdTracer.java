package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.PwdCmd;

import java.util.List;

public class PwdTracer implements ITracer{
    public String tracerRegex = "PWD";

    @Override
    public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
    }

    @Override
    public Cmd produceCmd(String message, List<String> args) {
        return new PwdCmd(args);
    }
}
