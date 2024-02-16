package univ.lille.sr.ftpserver.parsing.tracer;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.UserCmd;

import java.util.List;

public class UserTracer implements ITracer {
    private final String tracerRegex = "USER(?: [a-zA-Z0-9]+)?$";

   public boolean checkCmd(String message) {
        return message.matches(tracerRegex);
   }

   public Cmd produceCmd(String message, List<String> args) {
        return new UserCmd(args);
   }
}
