package univ.lille.sr.ftpserver.auth;

public class UserAuth {
    private final String username;
    private final String password;

    public UserAuth(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean authenticate(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }
}
