import java.util.Scanner;

public class Main {
    static final int SIZE = 20; // Spielfeldgröße

    public static void main(String[] args) {
        // Spiel Objekte
        Playingfield field = new Playingfield(SIZE);
        Snake snake = new Snake();
        Food food = createFood(snake);
        Scanner scanner = new Scanner(System.in);
        int score = 0; // Punktestand, +1 pro gefressenem Futter

        // Game-Loop
        while (true) {
            field.draw(snake, food);
            System.out.println("Punkte: " + score);
            System.out.print("Direction (w/a/s/d) or 'q' to quit: ");
            String input = scanner.nextLine();

            switch (input) {
                case "q":
                    System.out.println("Game Over.");
                    scanner.close();
                    return;
                case "w": snake.setDirection("up"); break;
                case "s": snake.setDirection("down"); break;
                case "a": snake.setDirection("left"); break;
                case "d": snake.setDirection("right"); break;
            }

            // Schlange bewegen
            snake.move();

            // Kopf der Schlange holen (Index 0)
            int[] head = snake.getHead();

            // --- WANDKOLLISION ---
            // Prüfen, ob der Kopf die Wand berührt (0 oder SIZE-1, also 19)
            if (head[0] <= 0 || head[0] >= SIZE - 1 || head[1] <= 0 || head[1] >= SIZE - 1) {
                field.draw(snake, food); // Noch einmal zeichnen, damit man den Crash sieht
                System.out.println("\nCRASH! Du bist gegen die Wand gefahren.");
                System.out.println("GAME OVER");
                scanner.close();
                return; // Beendet das Programm sofort
            }

            // --- SELBSTKOLLISION ---
            // Prüfen, ob der Kopf auf dem eigenen Körper steht
            if (snake.hitsItself()) {
                field.draw(snake, food); // Noch einmal zeichnen, damit man den Crash sieht
                System.out.println("\nCRASH! Du hast dich selbst gebissen.");
                System.out.println("GAME OVER");
                System.out.println("Deine Punkte: " + score);
                scanner.close();
                return;
            }

            // Kopf auf Futter: wachsen und neues Futter erzeugen
            if (snake.contains(food.getX(), food.getY())) {
                snake.grow();
                score++; // ein Punkt pro Futter
                food = createFood(snake);
            }
        }
    }

    // Neues Futter so lange würfeln, bis es nicht auf der Schlange liegt
    private static Food createFood(Snake snake) {
        Food food;
        do {
            food = new Food(SIZE);
        } while (snake.contains(food.getX(), food.getY()));
        return food;
    }
}