package univ.lille.sr.ftpserver;

public abstract class Command {

    private String argument;

    public Command(String argument) {
        this.argument = argument;
    }

    public abstract void execute();

    public String getArgument() {
        return this.argument;
    }

    // public abstract String execute();
    
}
