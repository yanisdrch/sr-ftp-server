package univ.lille.sr.ftpserver.context;

import univ.lille.sr.ftpserver.auth.UserAuth;
import univ.lille.sr.ftpserver.client.Client;

public class CmdContextBuilder {
    private Client client = null;
    private UserAuth userAuth = null;
    private String path = null;

    public CmdContextBuilder setClient(Client client) {
        this.client = client;
        return this;
    }

    public CmdContextBuilder setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
        return this;
    }

    public CmdContextBuilder setPath(String path) {
        this.path = path;
        return this;
    }

    public CmdContext build() {
        return new CmdContext(this.client, this.userAuth, this.path);
    }
}
