package univ.lille.sr.ftpserver.client;

import univ.lille.sr.ftpserver.auth.AuthState;

import java.io.*;
import java.net.Socket;

public class Client {
    private final Socket socket;
    private Socket dataSocket;
    private final PrintWriter out;
    private final BufferedReader in;
    private String filePath;

    private AuthState state;

    public Client(Socket socket) throws IOException {
        this.socket = socket;
        this.out = new PrintWriter(socket.getOutputStream(), true);
        this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.state = AuthState.NOT_AUTHENTICATED;
    }

    public void send(String message) {
        out.println(message);
    }

    public String receive() throws IOException {
        return in.readLine();
    }

    public void close() {
        try {
            this.out.close();
            this.in.close();
            this.socket.close();
        } catch (IOException e) {
            System.out.println("Error closing socket");
        }
    }

    public AuthState getAuthState() {
        return this.state;
    }

    public Socket getDataSocket() {
        return this.dataSocket;
    } 
    
    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setAuthState(AuthState state) {
        this.state = state;
    }

    public void setDataSocket(Socket dataSocket) {
        this.dataSocket = dataSocket;
    }

    public void resetAuthState() {
        this.state = AuthState.NOT_AUTHENTICATED;
    }

    public Socket getSocket() {
        return socket;
    }
}
