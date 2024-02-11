package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.PasswordCmd;

import java.util.List;

public class PasswordTracer implements ITracer{
    private final String tracerRegex = "PASS(?: [a-zA-Z0-9]+)?$";

    public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
    }

    public Cmd produceCmd(String message, List<String> args) {
        return new PasswordCmd(args);
    }
}
