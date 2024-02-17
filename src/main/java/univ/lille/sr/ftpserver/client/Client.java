package univ.lille.sr.ftpserver.client;

import univ.lille.sr.ftpserver.auth.AuthState;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.ServerSocket;


public class Client {
    private final Socket socket;
    private Socket dataSocket;
    private ServerSocket serverDataSocket;
    private final PrintWriter out;
    private final BufferedReader in;

    private AuthState state;

    public Client(Socket socket) throws IOException {
        this.socket = socket;
        this.serverDataSocket = null;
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

    public void sendFile(String path, OutputStream out) throws IOException {

        System.out.println("Sending file: " + path);

        try (FileInputStream fileInputStream = new FileInputStream(path)) {

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }

            out.flush();
        }
    }

    public void closeServerDataSocket() {
        try {
            this.serverDataSocket.close();
        } catch (IOException e) {
            System.out.println("Error closing data socket");
        }
    }

    public AuthState getAuthState() {
        return this.state;
    }

    public ServerSocket getServerDataSocket() {
        return this.serverDataSocket;
    }

    public Socket getDataSocket() {
        return this.dataSocket;
    }

    public void setServerDataSocket(ServerSocket serverDataSocket) {
        this.serverDataSocket = serverDataSocket;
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
}
