import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        // Initialize board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = '-';
            }
        }

        System.out.println("Initial Board:");
        printBoard(board);

        // Toss logic
        Random random = new Random();
        int tossResult = random.nextInt(2);

        if (tossResult == 0) {
            System.out.println("Player starts first!");
        } else {
            System.out.println("Computer starts first!");
        }

        Scanner scanner = new Scanner(System.in);

        // Get slot input
        int slot = getPlayerMove(scanner);

        // Convert slot to row/column
        int row = getRow(slot);
        int col = getCol(slot);

        System.out.println("Slot " + slot + " maps to:");
        System.out.println("Row: " + row);
        System.out.println("Column: " + col);

        scanner.close();
    }

    public static void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int getPlayerMove(Scanner scanner) {
        System.out.print("Enter a slot number (1-9): ");
        return scanner.nextInt();
    }

    public static int getRow(int slot) {
        return (slot - 1) / 3;
    }

    public static int getCol(int slot) {
        return (slot - 1) % 3;
    }
}