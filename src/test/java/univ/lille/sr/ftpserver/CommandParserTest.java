package univ.lille.sr.ftpserver;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CommandParserTest {
    private CommandParser parser;

    @Before
    public void setUp() {
        parser = new CommandParser();
    }

    @Test
    public void validCommandTest() {
        String command = "VALID";
        String[] parsedCommand = parser.parse(command);
        assertEquals("VALID", parsedCommand[0]);
        assertNull(parsedCommand[1]);
    }

    @Test
    public void validCommandWithArgumentTest() {
        String command = "VALID argument";
        String[] parsedCommand = parser.parse(command);
        assertEquals("VALID", parsedCommand[0]);
        assertEquals("argument", parsedCommand[1]);
    }

    @Test
    public void invalidCommandWithMultipleArgumentsTest() {
        String command = "VALID argument1 argument2";
        String[] parsedCommand = parser.parse(command);
        assertNull(parsedCommand);
    }

    @Test
    public void lowerCaseTest() {
        String command = "valid";
        String[] parsedCommand = parser.parse(command);
        assertEquals("VALID", parsedCommand[0]);
        assertNull(parsedCommand[1]);
    }

    @Test
    public void lowerAndUpperCaseTest() {
        String command = "vAlId";
        String[] parsedCommand = parser.parse(command);
        assertEquals("VALID", parsedCommand[0]);
        assertNull(parsedCommand[1]);
    }

    
}
