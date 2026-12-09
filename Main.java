import javax.swing.*;

public class Main {
    public static final int SIZE = 20; // Spielfeldgröße

    public static void main(String[] args) {
        // 1. Das Fenster (JFrame) erstellen
        JFrame window = new JFrame("Snake Game");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Beendet das Programm beim Schließen
        window.setResizable(false);

        // 2. Spielfeld (JPanel) erstellen und ins Fenster packen
        Playingfield field = new Playingfield(SIZE);
        window.add(field);

        // 3. Fenster an die Größe des Spielfelds anpassen und zentrieren
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        // 4. Den Fokus auf das Spielfeld setzen, damit die Tastatur funktioniert
        field.requestFocusInWindow();

        // 5. Der Timer: Lässt das Spiel alle 150 Millisekunden einen Schritt machen
        Timer timer = new Timer(300, e -> {
            field.updateGame(); // Logik (Bewegung, Kollision, Futter) aufrufen
            field.repaint();    // Bildschirm neu zeichnen
        });
        timer.start();
    }
}