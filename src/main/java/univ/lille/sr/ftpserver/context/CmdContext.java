package univ.lille.sr.ftpserver.context;

import univ.lille.sr.ftpserver.auth.UserAuth;
import univ.lille.sr.ftpserver.client.Client;


public class CmdContext {
    private Client client;
    private UserAuth userAuth;
    private String path;

    public CmdContext(Client client, UserAuth userAuth, String path) {
        this.client = client;
        this.userAuth = userAuth;
        this.path = path;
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
}
