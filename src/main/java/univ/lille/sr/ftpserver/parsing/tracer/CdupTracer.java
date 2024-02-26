package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.CdupCmd;
import univ.lille.sr.ftpserver.cmd.Cmd;

import java.util.List;

public class CdupTracer implements ITracer{
    public String tracerRegex = "CDUP";

    @Override
    public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
    }

    @Override
    public Cmd produceCmd(String message, List<String> args) {
        return new CdupCmd(args);
    }
}
