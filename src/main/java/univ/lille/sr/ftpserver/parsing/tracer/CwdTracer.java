package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.CwdCmd;

import java.util.List;

public class CwdTracer implements ITracer{
    private final String traceRegex = "CWD (.*)";
    @Override
    public boolean checkCmd(String message) {
        return message.matches(traceRegex);
    }

    @Override
    public Cmd produceCmd(String message, List<String> args) {
        return new CwdCmd(args);
    }
}
