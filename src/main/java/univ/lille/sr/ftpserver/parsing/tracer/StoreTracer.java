package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.StoreCmd;

import java.util.List;

public class StoreTracer implements ITracer{

    private final String tracerRegex = "STOR\\s+.+";
    @Override
    public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
    }

    @Override
    public Cmd produceCmd(String message, List<String> args) {
        return new StoreCmd(args);
    }
}
