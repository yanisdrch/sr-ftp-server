package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.ListCmd;

import java.util.List;

public class ListTracer implements ITracer{

    private final String tracerRegex = "LIST";
    @Override
    public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
    }

    @Override
    public Cmd produceCmd(String message, List<String> args) {
        return new ListCmd(args);
    }
}
