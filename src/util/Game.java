package util;

import java.util.Scanner;

public class Game {
    private Board board;
    private Player player1, player2;
    private Player currentPlayer;
    private boolean gameOver;

    public Game(String player1Name, String player2Name) {
        board = new Board();
        player1 = new Player(player1Name, 'X');
        player2 = new Player(player2Name, 'O');
        currentPlayer = player1;
        gameOver = false;
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        while (!gameOver) {
            board.displayBoard();
            System.out.println(currentPlayer.getName() + "'s turn (" + currentPlayer.getSymbol() + "): ");
            
            // Get the row and column from the user
            System.out.print("Enter row (0-2): ");
            int row = scanner.nextInt();
            System.out.print("Enter column (0-2): ");
            int col = scanner.nextInt();
            
            // Validate the move
            if (board.isCellEmpty(row, col)) {
                board.markCell(row, col, currentPlayer.getSymbol());
                if (board.checkWin(currentPlayer.getSymbol())) {
                    board.displayBoard();
                    System.out.println(currentPlayer.getName() + " wins!");
                    gameOver = true;
                } else if (board.isFull()) {
                    board.displayBoard();
                    System.out.println("It's a draw!");
                    gameOver = true;
                } else {
                    changeTurn();
                }
            } else {
                System.out.println("Invalid move, try again.");
            }
        }
        scanner.close();
    }

    public void changeTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public static void main(String[] args) {
        Game game = new Game("Player 1", "Player 2");
        game.startGame();
    }
}



