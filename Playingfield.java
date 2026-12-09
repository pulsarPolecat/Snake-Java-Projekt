import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;

/**
 * Repräsentiert die grafische Oberfläche und die Spiellogik des Snake-Spiels.
 * Erbt von JPanel, um auf den Bildschirm gezeichnet werden zu können.
 */
public class Playingfield extends JPanel {
    private int size;
    private int tileSize = 30; // Größe eines Feldes in Pixeln
    
    private Snake snake;
    private Food food;
    private int score = 0;
    private boolean gameOver = false;

    /**
     * Konstruktor für das Spielfeld.
     * @param size Die Dimension des Spielfelds (z.B. 20 für 20x20).
     */
    public Playingfield(int size) {
        this.size = size;
        
        // Panel-Einstellungen
        this.setPreferredSize(new Dimension(size * tileSize, size * tileSize));
        this.setBackground(Color.BLACK);
        this.setFocusable(true); // Wichtig, um Tastatur-Eingaben zu empfangen

        // Initialisiert Snake, Food und den Punktestand
        resetGame();

        // Tastatur-Listener für die Steuerung
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Q zum Beenden
                if (e.getKeyCode() == KeyEvent.VK_Q) {
                    System.exit(0);
                }
                
                // R zum Neustarten
                if (e.getKeyCode() == KeyEvent.VK_R) {
                    resetGame();
                    return;
                }

                // Wenn Game Over, keine Steuerung der Schlange mehr zulassen
                if (gameOver) return; 

                // WASD Steuerung
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_W: snake.setDirection("up"); break;
                    case KeyEvent.VK_S: snake.setDirection("down"); break;
                    case KeyEvent.VK_A: snake.setDirection("left"); break;
                    case KeyEvent.VK_D: snake.setDirection("right"); break;
                }
            }
        });
    }

    /**
     * Setzt das Spiel komplett auf den Anfangszustand zurück.
     * Wird im Konstruktor und bei Tastendruck 'R' aufgerufen.
     */
    private void resetGame() {
        this.snake = new Snake();
        this.food = createFood();
        this.score = 0;
        this.gameOver = false;
    }

    /**
     * Führt einen Spielschritt aus (wird vom Timer aufgerufen).
     * Prüft Kollisionen und aktualisiert den Zustand.
     */
    public void updateGame() {
        if (gameOver) return;

        snake.move();
        int[] head = snake.getHead();

        // 1. Wandkollision prüfen
        if (head[0] <= 0 || head[0] >= size - 1 || head[1] <= 0 || head[1] >= size - 1) {
            gameOver = true;
            return;
        }

        // 2. Selbstkollision prüfen
        if (snake.hitsItself()) {
            gameOver = true;
            return;
        }

        // 3. Fressen prüfen
        if (head[0] == food.getX() && head[1] == food.getY()) {
            snake.grow();
            score++;
            food = createFood();
        }
    }

    /**
     * Zeichnet das Spielfeld, die Schlange, das Futter und die UI-Texte.
     * Wird automatisch von Java aufgerufen, wenn repaint() ausgeführt wird.
     * @param g Das Graphics-Objekt zum Zeichnen.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Gitter durchlaufen und Objekte zeichnen
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (x == 0 || x == size - 1 || y == 0 || y == size - 1) {
                    g.setColor(Color.DARK_GRAY); // Wand
                    g.fillRect(x * tileSize, y * tileSize, tileSize, tileSize);
                } else if (x == food.getX() && y == food.getY()) {
                    g.setColor(Color.RED); // Futter
                    g.fillOval(x * tileSize + 5, y * tileSize + 5, tileSize - 10, tileSize - 10);
                } else if (snake.contains(x, y)) {
                    g.setColor(Color.GREEN); // Schlange
                    g.fillRect(x * tileSize, y * tileSize, tileSize, tileSize);
                }
            }
        }

        // HUD (Kopfzeile mit Punkten und Steuerung)
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Punkte: " + score, 10, 20);

        g.setColor(Color.LIGHT_GRAY);
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("[Q] Quit | [R] Restart", getWidth() - 150, 20);

        // Game Over Overlay
        if (gameOver) {
            g.setColor(new Color(0, 0, 0, 150)); // Halbtransparentes Schwarz
            g.fillRect(0, 0, getWidth(), getHeight());
            
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", getWidth() / 2 - 130, getHeight() / 2);
            
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Deine Punkte: " + score, getWidth() / 2 - 75, getHeight() / 2 + 40);
            g.drawString("Drücke 'R' für Neustart", getWidth() / 2 - 120, getHeight() / 2 + 80);
        }
    }

    /**
     * Erzeugt ein neues Futter-Objekt an einer zufälligen, freien Position.
     * @return Das neue Food-Objekt.
     */
    private Food createFood() {
        Food f;
        do {
            f = new Food(size);
        } while (snake.contains(f.getX(), f.getY())); // Wiederholen, falls Futter auf Schlange spawnt
        return f;
    }
}