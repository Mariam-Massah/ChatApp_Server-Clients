import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 20602;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("✅ Chat Server started on port " + port);
            System.out.println("⏳ Waiting for clients...");
            System.out.println("Press Ctrl+C to stop the server\n");

            int clientNumber = 0;
            while (true) {
                Socket socket = serverSocket.accept();
                clientNumber++;
                System.out.println("🆕 New client #" + clientNumber + " connected from " + socket.getRemoteSocketAddress());

                ClientHandler handler = new ClientHandler(socket);
                handler.start();
            }
        } catch (IOException e) {
            System.err.println("❌ Server error: " + e.getMessage());
        }
    }
}

// Termainal 1: javac Server.java ClientHandler.java Client.java
// Termainal 2 & 3: java Client