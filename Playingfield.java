import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;

public class Playingfield extends JPanel {
    private int size;
    private int tileSize = 30; // Wie groß ein Kästchen in Pixeln ist
    
    private Snake snake;
    private Food food;
    private int score = 0;
    private boolean gameOver = false;

    public Playingfield(int size) {
        this.size = size;
        
        // Panel-Einstellungen
        this.setPreferredSize(new Dimension(size * tileSize, size * tileSize));
        this.setBackground(Color.BLACK);
        this.setFocusable(true); // Wichtig, um Tastatur-Eingaben zu empfangen

        // Spiel starten / initialisieren
        resetGame();

        // Tastatur-Listener
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Q zum Beenden (funktioniert immer)
                if (e.getKeyCode() == KeyEvent.VK_Q) {
                    System.exit(0);
                }
                
                // R zum Neustarten (funktioniert immer)
                if (e.getKeyCode() == KeyEvent.VK_R) {
                    resetGame();
                    return;
                }

                // Wenn Game Over, keine Steuerung der Schlange mehr
                if (gameOver) return; 

                // W A S D Steuerung
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_W: snake.setDirection("up"); break;
                    case KeyEvent.VK_S: snake.setDirection("down"); break;
                    case KeyEvent.VK_A: snake.setDirection("left"); break;
                    case KeyEvent.VK_D: snake.setDirection("right"); break;
                }
            }
        });
    }

    // Setzt das Spiel komplett auf Anfang zurück
    public void resetGame() {
        this.snake = new Snake();
        this.food = createFood();
        this.score = 0;
        this.gameOver = false;
    }

    // Diese Methode wird vom Timer in der Main aufgerufen
    public void updateGame() {
        if (gameOver) return; // Wenn Game Over, passiert nichts mehr im Update

        snake.move();
        int[] head = snake.getHead();

        // Wandkollision
        if (head[0] <= 0 || head[0] >= size - 1 || head[1] <= 0 || head[1] >= size - 1) {
            gameOver = true;
            return;
        }

        // Selbstkollision
        if (snake.hitsItself()) {
            gameOver = true;
            return;
        }

        // Futter fressen
        if (head[0] == food.getX() && head[1] == food.getY()) {
            snake.grow();
            score++;
            food = createFood();
        }
    }

    // Hier wird gezeichnet (wird von repaint() aufgerufen)
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Spielfeld und Objekte zeichnen
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                
                // Wand
                if (x == 0 || x == size - 1 || y == 0 || y == size - 1) {
                    g.setColor(Color.DARK_GRAY);
                    g.fillRect(x * tileSize, y * tileSize, tileSize, tileSize);
                } 
                // Futter
                else if (x == food.getX() && y == food.getY()) {
                    g.setColor(Color.RED);
                    g.fillOval(x * tileSize + 5, y * tileSize + 5, tileSize - 10, tileSize - 10);
                } 
                // Schlange
                else if (snake.contains(x, y)) {
                    g.setColor(Color.GREEN);
                    g.fillRect(x * tileSize, y * tileSize, tileSize, tileSize);
                }
            }
        }

        // Punktestand anzeigen (oben links)
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Punkte: " + score, 10, 20);

        // Steuerungshinweis anzeigen (oben rechts)
        g.setColor(Color.LIGHT_GRAY);
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("[Q] Quit | [R] Restart", getWidth() - 150, 20);

        // Game Over Anzeige
        if (gameOver) {
            g.setColor(new Color(0, 0, 0, 150)); // Halbtransparentes Schwarz
            g.fillRect(0, 0, getWidth(), getHeight());
            
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", getWidth() / 2 - 130, getHeight() / 2);
            
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Deine Punkte: " + score, getWidth() / 2 - 75, getHeight() / 2 + 40);
            g.drawString("Drücke 'R' für einen Neustart", getWidth() / 2 - 140, getHeight() / 2 + 80);
        }
    }

    private Food createFood() {
        Food f;
        do {
            f = new Food(size);
        } while (snake.contains(f.getX(), f.getY()));
        return f;
    }
}