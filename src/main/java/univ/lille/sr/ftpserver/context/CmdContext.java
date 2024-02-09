package univ.lille.sr.ftpserver.context;

import java.util.ArrayList;
import java.util.List;


public class CmdContext {
    private final List<String> params;

    public CmdContext() {
        this.params = new ArrayList<>();
    }

    public void addParam(String param) {
        this.params.add(param);
    }

    public List<String> getParams() {
        return this.params;
    }
}
