package univ.lille.sr.ftpserver.parsing;

import univ.lille.sr.ftpserver.cmd.Cmd;
import univ.lille.sr.ftpserver.cmd.UnknownCmd;
import univ.lille.sr.ftpserver.parsing.tracer.ETracerWrapper;

import java.util.Arrays;
import java.util.List;

public class MessageParser {

    public Cmd parserCmd(String message){
        for (ETracerWrapper tracer : ETracerWrapper.values()) {
            if (tracer.getTracer().checkCmd(message)) {
                return tracer.getTracer().produceCmd(message, this.parserArgs(message));
            }
        }
        return new UnknownCmd(this.parserArgs(message));
    }

    public List<String> parserArgs(String message) {
        return Arrays.stream(message.split(" "))
                .skip(1)
                .toList();
    }
}
