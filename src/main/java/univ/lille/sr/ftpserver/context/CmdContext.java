package univ.lille.sr.ftpserver.context;

import univ.lille.sr.ftpserver.auth.UserAuth;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.data.DataHandler;


public class CmdContext {
    private final Client client;
    private final UserAuth userAuth;
    private final String rootPath;
    private String currentPath;
    private final DataHandler dataHandler;
    private final ClientHandler clientHandler;
    private String filePath;

    public CmdContext(Client client, UserAuth userAuth, String path, DataHandler dataHandler, String currentPath, ClientHandler clientHandler) {
        this.client = client;
        this.userAuth = userAuth;
        this.rootPath = path;
        this.dataHandler = dataHandler;
        this.currentPath = currentPath;
        this.clientHandler = clientHandler;
        this.filePath = null;
    }

    public Client getClient() {
        return this.client;
    }

    public UserAuth getUserAuth() {
        return this.userAuth;
    }
    public String getRootPath() {
        return this.rootPath;
    }

    public DataHandler getDataHandler() {
        return this.dataHandler;
    }

    public String getCurrentPath() {
        return this.currentPath;
    }

    public ClientHandler getClientHandler() {
        return this.clientHandler;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
