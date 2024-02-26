package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.QuitCmd;

import java.util.List;

public class QuitTracer implements ITracer{

    private final String tracerRegex = "QUIT";
    @Override
    public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
    }

    @Override
    public Cmd produceCmd(String message, List<String> args) {
        return new QuitCmd(args);
    }
}
