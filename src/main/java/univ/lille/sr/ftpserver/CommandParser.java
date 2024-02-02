package univ.lille.sr.ftpserver;

public class CommandParser {

    public Command parse(String command) {
        String[] parts = command.split(" ");

        if (parts.length > 2) {
            return null; 
        }

        String commandName = parts[0].toUpperCase();
        String argument = parts.length > 1 ? parts[1] : null;
    
        switch (commandName) {
            case "USER":
                return new UserCommand(argument);
            default:
                return null; // Retourne null si la commande n'est pas reconnue
        }
    }
}

