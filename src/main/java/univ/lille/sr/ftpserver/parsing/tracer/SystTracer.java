package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.SystCmd;
import java.util.List;

public class SystTracer implements ITracer {
    private final String tracerRegex = "SYST";

   public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
   }

   public Cmd produceCmd(String message, List<String> args) {
        return new SystCmd(args);
   }
}
