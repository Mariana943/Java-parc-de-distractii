//PersoanaHandler.java
import java.io.*;
import java.net.*;

/**
 * Clasa PersoanaHandler tratează fiecare client conectat la server.
 * Trimite toate mesajele pas cu pas către client.
 */
public class PersoanaHandler implements Runnable {
    private Socket socket;
    private Parc parc;

    public PersoanaHandler(Socket socket, Parc parc) {
        this.socket = socket;
        this.parc = parc;
    }

    @Override
    public void run() {
        try {
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            String nume = (String) in.readObject();

            // trimite mesaje pas cu pas la client
            parc.folosesteMasinuta(nume, msg -> {
                try {
                    out.writeObject(msg);
                    out.flush();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            // mesaj final (opțional)
            out.writeObject("✅ Simulare terminată pentru " + nume);
            out.flush();

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}