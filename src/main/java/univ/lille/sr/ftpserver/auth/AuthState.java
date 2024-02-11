package univ.lille.sr.ftpserver.auth;

public enum AuthState {
    NOT_AUTHENTICATED
            {
                @Override
                public AuthState next() {
                    return WAITING_FOR_PASSWORD;
                }
            },
    WAITING_FOR_PASSWORD
            {
                @Override
                public AuthState next() {
                    return AUTHENTICATED;
                }
            },
    AUTHENTICATED
            {
                @Override
                public AuthState next() {
                    return AUTHENTICATED;
                }
            };

    public abstract AuthState next();
}
