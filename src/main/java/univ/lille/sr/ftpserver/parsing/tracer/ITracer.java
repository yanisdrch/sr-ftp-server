package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;

import java.util.List;

public interface ITracer {
    boolean checkCmd(String message);
    Cmd produceCmd(String message, List<String> args);
}
