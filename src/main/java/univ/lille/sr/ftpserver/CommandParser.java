package univ.lille.sr.ftpserver;

public class CommandParser {

    public String[] parse(String command) {
        String[] parts = command.split(" ");

        if (parts.length > 2) {
            return null; 
        }

        String[] parsedCommand = new String[2];
        parsedCommand[0] = parts[0].toUpperCase();

        if (parts.length > 1) {
            parsedCommand[1] = parts[1];
        } else {
            parsedCommand[1] = null;
        }

        return parsedCommand;
    }
}

