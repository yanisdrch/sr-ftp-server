package univ.lille.sr.ftpserver.client;

import univ.lille.sr.ftpserver.auth.AuthState;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.ServerSocket;


public class Client {
    private final Socket socket;
    private ServerSocket dataSocket;
    private final PrintWriter out;
    private final BufferedReader in;

    private AuthState state;

    public Client(Socket socket) throws IOException {
        this.socket = socket;
        this.dataSocket = null;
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

    public ServerSocket getDataSocket() {
        return this.dataSocket;
    }

    public void setDataSocket(ServerSocket dataSocket) {
        this.dataSocket = dataSocket;
    }

    public void setAuthState(AuthState state) {
        this.state = state;
    }
    

    public void resetAuthState() {
        this.state = AuthState.NOT_AUTHENTICATED;
    }
}
