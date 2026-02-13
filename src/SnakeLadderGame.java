import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class Board {
    private final int size;
    private final Map<Integer, Integer> snakes;
    private final Map<Integer, Integer> ladders;

    public Board(int size) {
        this.size = size;
        this.snakes = new HashMap<>();
        this.ladders = new HashMap<>();
        initializeBoard();
    }

    private void initializeBoard() {
        // Define some snakes
        snakes.put(16, 6);
        snakes.put(47, 26);
        snakes.put(49, 11);
        snakes.put(56, 53);
        snakes.put(62, 19);
        snakes.put(64, 60);
        snakes.put(87, 24);
        snakes.put(93, 73);
        snakes.put(95, 75);
        snakes.put(98, 78);

        // Define some ladders
        ladders.put(1, 38);
        ladders.put(4, 14);
        ladders.put(9, 31);
        ladders.put(21, 42);
        ladders.put(28, 84);
        ladders.put(36, 44);
        ladders.put(51, 67);
        ladders.put(71, 91);
        ladders.put(80, 100);
    }

    public int move(int currentPos, int diceRoll) {
        int newPos = currentPos + diceRoll;

        if (newPos > size) {
            return currentPos; // Stay in the same position if roll exceeds board size
        }

        if (snakes.containsKey(newPos)) {
            System.out.println("Oh no! Snake at " + newPos + " takes you to " + snakes.get(newPos));
            return snakes.get(newPos);
        }

        if (ladders.containsKey(newPos)) {
            System.out.println("Great! Ladder at " + newPos + " takes you to " + ladders.get(newPos));
            return ladders.get(newPos);
        }

        return newPos;
    }

    public int getSize() {
        return size;
    }
}

class Dice {
    private final Random random = new Random();

    public int roll() {
        return random.nextInt(6) + 1; // Roll between 1 and 6
    }
}

class Player {
    private final String name;
    private int position;

    public Player(String name) {
        this.name = name;
        this.position = 0;
    }

    public void move(int newPosition) {
        this.position = newPosition;
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }
}

class Game implements Runnable {
    private final Board board;
    private final List<Player> players;
    private final Dice dice;
    private boolean isGameOver;

    public Game(List<Player> players, int boardSize) {
        this.board = new Board(boardSize);
        this.players = players;
        this.dice = new Dice();
        this.isGameOver = false;
    }

    @Override
    public void run() {
        while (!isGameOver) {
            for (Player player : players) {
                int diceRoll = dice.roll();
                System.out.println(player.getName() + " rolled a " + diceRoll);

                int newPosition = board.move(player.getPosition(), diceRoll);
                player.move(newPosition);

                System.out.println(player.getName() + " is now at position " + newPosition);

                if (newPosition == board.getSize()) {
                    System.out.println("🎉 " + player.getName() + " wins the game! 🎉");
                    isGameOver = true;
                    break;
                }

                try {
                    Thread.sleep(1000); // Simulate delay for better readability
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}

public class SnakeLadderGame {
    public static void main(String[] args) {
        List<Player> players = Arrays.asList(new Player("Alice"), new Player("Bob"),new Player("Jane"));
        List<Player> players1 = Arrays.asList(new Player("Avinish"), new Player("Ruby"));

        ExecutorService executor = Executors.newCachedThreadPool();
        executor.submit(new Game(players, 100));
       // executor.submit(new Game(players1, 100));

        executor.shutdown();
        try {
            executor.awaitTermination(10, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Game over!");
    }
}
