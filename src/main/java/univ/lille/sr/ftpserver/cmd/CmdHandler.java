package univ.lille.sr.ftpserver.cmd;

public class CmdHandler {

    public void execute(PasswordCmd command) {
        System.out.println("TODO PASS");
    }

    public void execute(UserCmd command) {
        System.out.println("TODO USER");
    }
    
    public void execute(UnknownCmd command) {
        System.out.println("TODO UNKNOWN");
    }
}
