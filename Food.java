import java.util.Random;

/**
 * Repräsentiert ein Futterstück im Spiel.
 * Hat eine zufällige Position auf dem Spielfeld.
 */
public class Food {
    // final, weil sich die Position nach der Erstellung nicht mehr ändert
    private final int x;
    private final int y;

    /**
     * Konstruktor, der das Futter zufällig positioniert.
     * @param playingFieldSize Die Größe des Spielfelds.
     */
    public Food(int playingFieldSize) {
        Random random = new Random();
        // nextInt(size - 2) + 1 sorgt dafür, dass das Futter nie auf der Wand (0 oder max) liegt
        this.x = random.nextInt(playingFieldSize - 2) + 1;
        this.y = random.nextInt(playingFieldSize - 2) + 1;
    }

    public int getX() { 
        return x; 
    }
    
    public int getY() { 
        return y; 
    }
}