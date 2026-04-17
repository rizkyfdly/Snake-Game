import java.util.Random;
import java.util.Scanner;

public class Game {
    private Snake snake;
    private int foodX, foodY;
    private boolean running;

    public Game() {
        snake = new Snake();
        spawnFood();
        running = true;
    }

    private void spawnFood() {
        Random rand = new Random();
        foodX = rand.nextInt(10);
        foodY = rand.nextInt(10);
    }

    public void start() {
        Scanner input = new Scanner(System.in);

        while (running) {
            printBoard();

            System.out.print("Arah (w/a/s/d): ");
            String move = input.nextLine();

            switch (move) {
                case "w": snake.setDirection("UP"); break;
                case "s": snake.setDirection("DOWN"); break;
                case "a": snake.setDirection("LEFT"); break;
                case "d": snake.setDirection("RIGHT"); break;
            }

            snake.move();

            int[] head = snake.getBody().getFirst();

            // cek makan
            if (head[0] == foodX && head[1] == foodY) {
                snake.getBody().add(new int[]{foodX, foodY});
                spawnFood();
            }

            // cek tabrakan dinding
            if (head[0] < 0 || head[0] >= 10 || head[1] < 0 || head[1] >= 10) {
                System.out.println("💀 Game Over!");
                running = false;
            }
        }
    }

    private void printBoard() {
        System.out.println("\n=== SNAKE GAME ===");

        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                boolean printed = false;

                for (int[] part : snake.getBody()) {
                    if (part[0] == x && part[1] == y) {
                        System.out.print("O ");
                        printed = true;
                        break;
                    }
                }

                if (!printed) {
                    if (x == foodX && y == foodY) {
                        System.out.print("🍎 ");
                    } else {
                        System.out.print(". ");
                    }
                }
            }
            System.out.println();
        }
    }
}