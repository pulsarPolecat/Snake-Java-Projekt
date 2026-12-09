import javax.swing.*;

/**
 * Hauptklasse des Snake-Spiels.
 * Initialisiert das Fenster (JFrame) und startet den Game-Loop (Timer).
 */
public class Main {
    
    // Konstante für die Spielfeldgröße (20x20)
    public static final int SIZE = 20; 

    /**
     * Einstiegspunkt des Programms.
     * @param args Kommandozeilenargumente (nicht genutzt)
     */
    public static void main(String[] args) {
        // 1. Das Hauptfenster erstellen
        JFrame window = new JFrame("Snake Game");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Beendet Java beim Schließen
        window.setResizable(false);

        // 2. Das Spielfeld-Panel erstellen und hinzufügen
        Playingfield field = new Playingfield(SIZE);
        window.add(field);

        // 3. Fenster an die Größe des Panels anpassen und zentrieren
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        // 4. Fokus auf das Spielfeld setzen, um Tastatureingaben zu empfangen
        field.requestFocusInWindow();

        // 5. Der Timer (Game-Loop): Ruft alle 300ms die Update- und Zeichnen-Methoden auf.
        Timer timer = new Timer(300, e -> {
            field.updateGame(); // Spiellogik (Bewegung, Kollisionen)
            field.repaint();    // Grafik neu zeichnen
        });
        timer.start();
    }
}