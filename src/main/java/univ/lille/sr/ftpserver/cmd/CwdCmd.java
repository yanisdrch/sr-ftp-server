package univ.lille.sr.ftpserver.cmd;

import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.context.CmdContext;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.stream.Stream;

public class CwdCmd extends Cmd{

    public static final String FAILED_TO_CHANGE_DIRECTORY = "550 Failed to change directory.";
    private String separator = "/";

    public static void main(String[] args) {
        String rootPath = "E:\\Master\\SR\\sr_projet_2_truyen_derouiche\\.";
        String path = "\\\\src";
        path = path.replace("\\\\", "/");
        String concatenatedPath = rootPath + path;
        System.out.println(path);
    }
    public CwdCmd(List<String> args) {
        super(args);
        if (System.getProperty("os.name").startsWith("Windows")) {
            this.separator = "\\";
        }
    }


    @Override
    public String toString() {
        return "CwdCmd[args = " + this.args + "]";
    }

    @Override
    public void execute(CmdContext context) {
        Client client = context.getClient();
        ClientHandler clientHandler = context.getClientHandler();
        String concatenatedPath = concatPath( context.getCurrentPath(), this.args.get(0));
        String formattedPath = formatPath(concatenatedPath);
        System.out.println("Formatted path: " + formattedPath);

        Path path = Paths.get(context.getRootPath() + formattedPath);
        boolean exists = Files.exists(path);
        boolean isDirectory = Files.isDirectory(path);
        if (exists && isDirectory) {
            clientHandler.setCurrentPath(formatDisplayPath(formattedPath));
            System.out.println("Current path: " + formattedPath);
            client.send("250 \""+ formatDisplayPath(formattedPath) +"\" is the current directory.");
        } else {
            client.send(FAILED_TO_CHANGE_DIRECTORY);
        }
    }

    public String formatPath(String path) {
        List<String> pathList = stringToList(path);
        return restructurePath(pathList);
    }

    private String concatPath(String currentPath, String newPath) {
        if (newPath.startsWith("/")) {
            return currentPath + newPath;
        }else {
            return currentPath + "/" + newPath;
        }
    }

    private String formatDisplayPath(String path) {
        return path.replace("\\", "/");
    }

    private List<String> stringToList(String path) {
        List<String> list = Stream.of(path.split("/")).filter(s -> !s.isEmpty()).toList();
        System.out.println("List: " + list);
        return list;
    }

    private String restructurePath(List<String> pathList) {
        List<String> filteredpathlist = pathList.stream()
                .filter(s -> !s.equals("."))
                .toList();
        return removeBackTracking(filteredpathlist).stream()
                .reduce("",(acc, b) -> acc + this.separator + b);
    }

    private List<String> removeBackTracking(List<String> pathList) {
        List<String> modifiedList = new ArrayList<>();
        for (String s : pathList) {
            if (s.equals("..")) {
                if (!modifiedList.isEmpty()) {
                    modifiedList.remove(modifiedList.size() - 1);
                }
            } else {
                modifiedList.add(s);
            }
        }
        return modifiedList;
    }
    @Override
    public CmdContext getCmdContext(ClientHandler clientHandler) {
        return clientHandler.createCurrrentCmdContext(this);
    }
}
