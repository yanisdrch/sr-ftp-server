package univ.lille.sr.ftpserver.cmd;

import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class ListCmd extends Cmd{
    public ListCmd(List<String> args) {
        super(args);
    }

    @Override
    public String toString() {
        return null;
    }

    @Override
    public void execute(CmdContext context) {
        System.out.print(this.getDirectoryContent(context.getPath()));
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
                this.getFileDate(file),
                file.getName());
    }

    private String getFileGroup(File file){
        try{
            return Files.getAttribute(file.toPath(), "posix:group").toString();
        }catch (IOException e){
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

    private String getFileDate(File file){
        try{
            return Files.readAttributes(file.toPath(), BasicFileAttributes.class).creationTime().toString();
        }catch (IOException e){
            return "unknown";
        }
    }

    private String getFilePermissions(File file){
        try{
            Set<PosixFilePermission> permissions = Files.getPosixFilePermissions(file.toPath());
            return PosixFilePermissions.toString(permissions);
        }catch (IOException e){
            return "---------";
        }
    }
}
