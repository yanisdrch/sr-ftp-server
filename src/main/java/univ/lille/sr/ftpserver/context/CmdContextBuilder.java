package univ.lille.sr.ftpserver.context;

import univ.lille.sr.ftpserver.auth.UserAuth;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.client.ClientHandler;
import univ.lille.sr.ftpserver.data.DataHandler;

public class CmdContextBuilder {
    private Client client = null;
    private UserAuth userAuth = null;
    private String rootPath = null;
    private String currentPath = null;
    private DataHandler dataHandler = null;
    private ClientHandler clientHandler = null;

    public CmdContextBuilder setClient(Client client) {
        this.client = client;
        return this;
    }

    public CmdContextBuilder setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
        return this;
    }

    public CmdContextBuilder setRootPath(String path) {
        this.rootPath = path;
        return this;
    }

    public CmdContextBuilder setDataHandler(DataHandler dataHandler) {
        this.dataHandler = dataHandler;
        return this;
    }

    public CmdContextBuilder setCurrentPath(String currentPath) {
        this.currentPath = currentPath;
        return this;
    }

    public CmdContextBuilder setClientHandler(ClientHandler clientHandler) {
        this.clientHandler = clientHandler;
        return this;
    }

    public CmdContext build() {
        return new CmdContext(this.client,
                this.userAuth,
                this.rootPath,
                this.dataHandler,
                this.currentPath,
                this.clientHandler);
    }
}
