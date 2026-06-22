//InterfataGrafica.java
import javax.swing.*;
import java.awt.*;

/**
 * Interfața grafică pentru pornirea simulării.
 */
public class InterfataGrafica extends JFrame {
    private JTextArea textArea;

    public InterfataGrafica() {
        setTitle("🎡 Parc de distracții");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        JButton button = new JButton("Start Parc");
        button.addActionListener(e -> pornesteClient());

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(button, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void pornesteClient() {
        textArea.append("▶ Client pornit...\n");
        new Thread(() -> Client.startClient(textArea)).start();
    }

    public static void main(String[] args) {
        new InterfataGrafica();
    }
}