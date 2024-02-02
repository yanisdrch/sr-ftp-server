package univ.lille.sr.ftpserver;
import org.junit.Test;
import static org.junit.Assert.*;

public class CommandParserTest {
    @Test
    public void testParseUserCommand() {
        CommandParser parser = new CommandParser();
        Command command = parser.parse("USER arg");

        assertTrue(command instanceof UserCommand);
        assertEquals("arg", command.getArgument());
    }

    @Test
    public void testParseUnknownCommand() {
        CommandParser parser = new CommandParser();
        Command command = parser.parse("UNKNOWN arg");

        assertNull(command);
    }

    @Test
    public void testParseCommandWithTooManyArguments() {
        CommandParser parser = new CommandParser();
        Command command = parser.parse("USER arg1 arg2");

        assertNull(command);
    }
}