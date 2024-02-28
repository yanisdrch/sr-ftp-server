package univ.lille.sr.ftpserver.parsing.tracer;

public enum ETracerWrapper {
    USER(new UserTracer()),
    PASS(new PasswordTracer()),
    PASV(new PasvTracer()),
    LIST(new ListTracer()),
    QUIT(new QuitTracer()),
    PWD(new PwdTracer()),
    SYST(new SystTracer()),
    STOR(new StoreTracer());

    private final ITracer tracer;

    ETracerWrapper(ITracer tracer) {
        this.tracer = tracer;
    }

    public ITracer getTracer() {
        return this.tracer;
    }
}
