import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        // Create board
        char[][] board = new char[3][3];

        // Initialize board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = '-';
            }
        }

        // Display board
        System.out.println("Initial Board:");
        printBoard(board);

        // Toss logic
        Random random = new Random();
        int tossResult = random.nextInt(2);

        String currentPlayer;

        if (tossResult == 0) {
            currentPlayer = "Player";
        } else {
            currentPlayer = "Computer";
        }

        System.out.println(currentPlayer + " starts first!");

        // Human player input
        Scanner scanner = new Scanner(System.in);
        int slot = getPlayerMove(scanner);

        System.out.println("You selected slot: " + slot);

        scanner.close();
    }

    // Print board method
    public static void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Read player move
    public static int getPlayerMove(Scanner scanner) {
        System.out.print("Enter a slot number (1-9): ");
        int slot = scanner.nextInt();
        return slot;
    }
}