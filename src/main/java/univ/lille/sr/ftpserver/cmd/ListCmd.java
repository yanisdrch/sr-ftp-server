package univ.lille.sr.ftpserver.cmd;

import univ.lille.sr.ftpserver.auth.AuthState;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

public class ListCmd extends Cmd{

    public static final String DATA_TRANSFER_OK = "150 Here comes the directory listing.";
    public static final String DATE_FORMAT = "MM dd yyyy ";
    public static final String NOT_LOGGED_IN = "530 Not logged in.";

    public ListCmd(List<String> args) {
        super(args);
    }

    @Override
    public String toString() {
        return null;
    }

    @Override
    public void execute(CmdContext context) {
        if (context.getClient().getAuthState() == AuthState.AUTHENTICATED){
            System.out.print(this.getDirectoryContent(context.getRootPath()));
            context.getDataHandler().setDataToSend(
                    this.getDirectoryContent(context.getRootPath()).getBytes(StandardCharsets.UTF_8)
            );
            context.getClient().send(DATA_TRANSFER_OK);
        }else{
            context.getClient().send(NOT_LOGGED_IN);
        }
    }

    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }

    private String getDirectoryContent(String directory){
        return Stream.of(new File(directory).listFiles())
                .map(this::formatDirectoryContent)
                .reduce("", (acc, name) -> acc + name + "\n");
    }

    private String formatDirectoryContent(File file){
        return String.format("%s%s %s %s %s %s %s",
                file.isDirectory() ? "d" : "-",
                this.getFilePermissions(file),
                file.length(),
                this.getFileOwner(file),
                this.getFileGroup(file),
                this.formatFileDate(this.getFileDate(file)),
                file.getName());
    }

    private String getFileGroup(File file){
        try{
            return Files.getAttribute(file.toPath(), "posix:group").toString();
        }catch (IOException | UnsupportedOperationException e){
            return "unknown";
        }
    }
    private String getFileOwner(File file){
        try{
            return Files.getOwner(file.toPath()).getName();
        }catch (IOException e){
            return "unknown";
        }
    }

    private String formatFileDate(FileTime fileTime){
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_FORMAT);

        return simpleDateFormat.format( new Date( fileTime.toMillis() ) );
    }

    private FileTime getFileDate(File file){
        try{
            return Files.readAttributes(file.toPath(), BasicFileAttributes.class).creationTime();
        }catch (IOException | UnsupportedOperationException e){
            return FileTime.from(0, TimeUnit.MILLISECONDS);
        }
    }

    private String getFilePermissions(File file){
        try{
            Set<PosixFilePermission> permissions = Files.getPosixFilePermissions(file.toPath());
            return PosixFilePermissions.toString(permissions);
        }catch (IOException | UnsupportedOperationException e){
            return "---------";
        }
    }
}
