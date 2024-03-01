package univ.lille.sr.ftpserver.parsing.tracer;

public enum ETracerWrapper {
    USER(new UserTracer()),
    PASS(new PasswordTracer()),
    PASV(new PasvTracer()),
    LIST(new ListTracer()),
    PWD(new PwdTracer()),
    CDUP(new CdupTracer()),
    QUIT(new QuitTracer()),
    SYST(new SystTracer()),
    CWD(new CwdTracer()),
    RETR(new RetrTracer()),
    STOR(new StoreTracer());

    private final ITracer tracer;

    ETracerWrapper(ITracer tracer) {
        this.tracer = tracer;
    }

    public ITracer getTracer() {
        return this.tracer;
    }
}
