import java.util.ArrayList;

public class Snake {
    private ArrayList<int[]> body = new ArrayList<>(); // Index 0 = Kopf
    private String direction = "right";
    private boolean shouldGrow = false; // true = beim nächsten move() wachsen

    public Snake() {
        // Start in der Mitte: Kopf, Körper, Schwanz
        body.add(new int[]{10, 10});
        body.add(new int[]{9, 10});
        body.add(new int[]{8, 10});
    }

    public ArrayList<int[]> getBody() { return body; }
    public int[] getHead() { return body.get(0); }
    public void grow() { shouldGrow = true; }

    // Richtung ändern, aber nicht direkt umdrehen (sonst beißt sich die Schlange sofort)
    public void setDirection(String d) {
        if (direction.equals("up") && d.equals("down")) return;
        if (direction.equals("down") && d.equals("up")) return;
        if (direction.equals("left") && d.equals("right")) return;
        if (direction.equals("right") && d.equals("left")) return;
        direction = d;
    }

    // Prüft, ob die Schlange auf Feld (x, y) liegt
    public boolean contains(int x, int y) {
        for (int[] p : body) if (p[0] == x && p[1] == y) return true;
        return false;
    }

    // Prüft, ob der Kopf auf einem Teil des eigenen Körpers steht
    // Start bei Index 1, weil Index 0 der Kopf selbst ist
    public boolean hitsItself() {
        int[] head = getHead();
        for (int i = 1; i < body.size(); i++) {
            int[] part = body.get(i);
            if (part[0] == head[0] && part[1] == head[1]) return true;
        }
        return false;
    }

    public void move() {
        int x = getHead()[0], y = getHead()[1];
        switch (direction) {
            case "up":    y--; break;
            case "down":  y++; break;
            case "left":  x--; break;
            case "right": x++; break;
        }
        body.add(0, new int[]{x, y}); // neuer Kopf vorne
        // Schwanz nur entfernen, wenn nicht gefressen wurde
        if (shouldGrow) shouldGrow = false;
        else body.remove(body.size() - 1);
    }
}