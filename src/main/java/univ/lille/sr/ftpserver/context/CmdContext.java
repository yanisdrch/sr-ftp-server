package univ.lille.sr.ftpserver.context;

import univ.lille.sr.ftpserver.auth.UserAuth;
import univ.lille.sr.ftpserver.client.Client;
import univ.lille.sr.ftpserver.data.DataHandler;


public class CmdContext {
    private Client client;
    private UserAuth userAuth;
    private String path;
    private DataHandler dataHandler;

    public CmdContext(Client client, UserAuth userAuth, String path, DataHandler dataHandler) {
        this.client = client;
        this.userAuth = userAuth;
        this.path = path;
        this.dataHandler = dataHandler;
    }

    public Client getClient() {
        return this.client;
    }

    public UserAuth getUserAuth() {
        return this.userAuth;
    }
    public String getPath() {
        return this.path;
    }

    public DataHandler getDataHandler() {
        return this.dataHandler;
    }
}
