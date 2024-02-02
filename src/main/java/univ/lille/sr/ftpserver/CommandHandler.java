package univ.lille.sr.ftpserver;

public class CommandHandler {


    public void run(Command command) {
        System.out.println(command.getArgument());
    }

    public void execute(UserCommand command) {
        System.out.println("USER");
    }

    //public void execute(PasswordCommand command) {
    //    System.out.println("PASS");
    //}


}