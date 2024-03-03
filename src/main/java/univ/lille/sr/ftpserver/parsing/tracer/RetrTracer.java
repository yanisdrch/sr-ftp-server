package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.RetrCmd;

import java.util.List;

public class RetrTracer implements ITracer{
    private String tracerRegex = "RETR (.*)";

    @Override
    public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
    }

    @Override
    public Cmd produceCmd(String message, List<String> args) {
        return new RetrCmd(args);
    }
}
