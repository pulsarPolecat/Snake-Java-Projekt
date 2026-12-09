import java.util.ArrayList;

/**
 * Repräsentiert die Schlange im Spiel.
 * Verwaltet die Positionen des Körpers und die Bewegungslogik.
 */
public class Snake {
    // Liste der Koordinaten (Index 0 ist der Kopf)
    private final ArrayList<int[]> body = new ArrayList<>(); 
    private String direction = "right";
    private boolean shouldGrow = false;

    /**
     * Konstruktor: Erstellt die Schlange mit einer Startlänge von 3.
     */
    public Snake() {
        body.add(new int[]{10, 10}); // Kopf
        body.add(new int[]{9, 10});  // Körper
        body.add(new int[]{8, 10});  // Schwanz
    }

    public ArrayList<int[]> getBody() { return body; }
    public int[] getHead() { return body.get(0); }

    /**
     * Markiert die Schlange so, dass sie beim nächsten Schritt wächst.
     */
    public void grow() { 
        shouldGrow = true; 
    }

    /**
     * Ändert die Bewegungsrichtung, verhindert aber das direkte Umdrehen.
     * @param d Die neue Richtung ("up", "down", "left", "right").
     */
    public void setDirection(String d) {
        if (direction.equals("up") && d.equals("down")) return;
        if (direction.equals("down") && d.equals("up")) return;
        if (direction.equals("left") && d.equals("right")) return;
        if (direction.equals("right") && d.equals("left")) return;
        direction = d;
    }

    /**
     * Prüft, ob sich die Schlange an der Position (x, y) befindet.
     * @param x Die X-Koordinate.
     * @param y Die Y-Koordinate.
     * @return true, wenn ein Teil der Schlange dort ist, sonst false.
     */
    public boolean contains(int x, int y) {
        for (int[] p : body) {
            if (p[0] == x && p[1] == y) return true;
        }
        return false;
    }

    /**
     * Prüft, ob der Kopf mit dem eigenen Körper kollidiert (Selbstbiss).
     * @return true, wenn eine Kollision stattgefunden hat.
     */
    public boolean hitsItself() {
        int[] head = getHead();
        // Start bei 1, da Index 0 der Kopf selbst ist
        for (int i = 1; i < body.size(); i++) {
            int[] part = body.get(i);
            if (part[0] == head[0] && part[1] == head[1]) return true;
        }
        return false;
    }

    /**
     * Bewegt die Schlange einen Schritt in die aktuelle Richtung.
     * Fügt vorne ein neues Körperteil hinzu und entfernt hinten eins (außer sie wächst).
     */
    public void move() {
        int x = getHead()[0], y = getHead()[1];
        
        switch (direction) {
            case "up":    y--; break;
            case "down":  y++; break;
            case "left":  x--; break;
            case "right": x++; break;
        }
        
        body.add(0, new int[]{x, y}); // Neuer Kopf vorne anfügen
        
        if (shouldGrow) {
            shouldGrow = false; // Wachstum beenden, diesmal Schwanz dran lassen
        } else {
            body.remove(body.size() - 1); // Schwanz entfernen
        }
    }
}