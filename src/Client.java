//Client.java
import java.io.*;
import java.net.*;
import javax.swing.JTextArea;

/**
 * Clasa Client reprezintă o persoană din parc.
 * Funcționează atât cu GUI, cât și fără.
 */
public class Client {

    public static void main(String[] args) {
        startClient(null); // fără GUI
    }

    public static void startClient(JTextArea textArea) {
        try {
            Socket socket = new Socket("localhost", 1234);

            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            String nume = "Persoana-" + Thread.currentThread().getId();
            print(textArea, "⏳ " + nume + " se conectează la server...");

            out.writeObject(nume);
            out.flush();

            // primim mesajele pas cu pas de la server
            Object mesaj;
            while ((mesaj = in.readObject()) != null) {
                if (mesaj instanceof String) {
                    print(textArea, (String) mesaj);
                }
            }

            socket.close();
        } catch (EOFException eof) {
            // flux închis normal
        } catch (Exception e) {
            e.printStackTrace();
            print(textArea, "❌ Eroare client: " + e.getMessage());
        }
    }

    private static void print(JTextArea textArea, String msg) {
        System.out.println(msg);
        if (textArea != null) {
            textArea.append(msg + "\n");
        }
    }
}
