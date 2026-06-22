//Server.java
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Clasa Server gestionează conexiunile clienților și accesul la parc.
 */
public class Server {
    private static final int PORT = 1234;

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            System.out.println("✅ Server pornit pe port " + PORT + " și așteaptă clienți...");

            Parc parc = new Parc(3); // 3 mașinuțe disponibile

            while (true) {
                Socket client = serverSocket.accept();
                System.out.println("👤 Client conectat: " + client.getInetAddress());

                Thread t = new Thread(new PersoanaHandler(client, parc));
                t.start(); // thread separat pentru fiecare client
            }

        } catch (IOException e) {
            System.out.println("❌ Eroare server: " + e.getMessage());
        }
    }
}