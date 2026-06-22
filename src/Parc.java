//Parc.java
import java.util.concurrent.Semaphore;
import java.util.function.Consumer;

/**
 * Clasa Parc gestionează accesul persoanelor la mașinuțele din parc.
 * Folosește semafor pentru a controla numărul de mașinuțe disponibile.
 */
public class Parc {
    private final Semaphore semafor;

    public Parc(int nrMasinute) {
        semafor = new Semaphore(nrMasinute, true); // fair = true
    }

    /**
     * Metodă pentru folosirea unei mașinuțe.
     * Trimite mesaje pas cu pas prin callback (Consumer<String>)
     * @param nume numele persoanei
     * @param callback metoda care primește mesajul (trimite la client sau GUI)
     */
    public void folosesteMasinuta(String nume, Consumer<String> callback) throws InterruptedException {
        callback.accept("⏳ " + nume + " așteaptă o mașinuță liberă...");
        semafor.acquire(); // ocupă mașinuța

        try {
            callback.accept("🚗 " + nume + " a urcat într-o mașinuță!");
            Thread.sleep(2000);

            callback.accept("💥 " + nume + " se ciocnește cu alte mașinuțe...");
            Thread.sleep(1000);

            callback.accept("✅ " + nume + " a terminat cursa.");
        } finally {
            callback.accept("⬇️ " + nume + " a coborât din mașinuță!");
            semafor.release(); // eliberăm mașinuța
        }
    }
}