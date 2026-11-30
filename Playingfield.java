public class Playingfield {
    private int size;

    public Playingfield(int size) {
        this.size = size;
    }

    public void draw(Snake snake, Food food) {
        StringBuilder sb = new StringBuilder(); // ganzes Feld sammeln, dann einmal ausgeben

        // Cursor nach oben, Bildschirm und Scroll-Verlauf leeren.
        // Alles in einer Ausgabe, deshalb flackert es kaum.
        sb.append("\033[H\033[2J\033[3J");

        // Jedes Feld besteht aus zwei Zeichen, damit das Spielfeld quadratisch aussieht
        // (ein Zeichen im Terminal ist etwa doppelt so hoch wie breit)
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (x == 0 || x == size - 1 || y == 0 || y == size - 1) {
                    sb.append("##");                         // Wand
                } else if (x == food.getX() && y == food.getY()) {
                    sb.append("* ");                         // Futter
                } else if (snake.contains(x, y)) {
                    sb.append("O ");                         // Schlange
                } else {
                    sb.append("  ");                         // leeres Feld
                }
            }
            sb.append('\n');
        }

        System.out.print(sb);
        System.out.flush();
    }
}