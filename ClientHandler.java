import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ClientHandler extends Thread {
    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;
    private String clientId;
    private static AtomicInteger clientCounter = new AtomicInteger(0);

    public ClientHandler(Socket socket) {
        this.socket = socket;
        int id = clientCounter.incrementAndGet();
        this.clientId = "Client-" + id;
    }

    @Override
    public void run() {
        try {
            input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            output = new PrintWriter(socket.getOutputStream(), true);

            output.println("✅ Welcome " + clientId + "! Type 'exit' to disconnect.");
            System.out.println("🟢 " + clientId + " connected");

            String message;
            while ((message = input.readLine()) != null) {
                if (message.equalsIgnoreCase("exit")) {
                    output.println("Goodbye!");
                    break;
                }
                System.out.println("💬 " + clientId + ": " + message);
                output.println("🔄 Echo: " + message);
            }
        } catch (IOException e) {
            System.out.println("⚠️ " + clientId + " connection lost: " + e.getMessage());
        } finally {
            try {
                if (input != null) input.close();
                if (output != null) output.close();
                if (socket != null && !socket.isClosed()) socket.close();
            } catch (IOException e) {
                System.out.println("Error closing resources for " + clientId);
            }
            System.out.println("🔴 " + clientId + " disconnected");
        }
    }
}