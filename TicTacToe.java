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

        char currentSymbol;

        if (tossResult == 0) {
            System.out.println("Player starts first!");
            currentSymbol = 'X';
        } else {
            System.out.println("Computer starts first!");
            currentSymbol = 'O';
        }

        Scanner scanner = new Scanner(System.in);

        int slot = getPlayerMove(scanner);

        int row = getRow(slot);
        int col = getCol(slot);

        if (isValidMove(board, row, col)) {
            placeMove(board, row, col, currentSymbol);

            System.out.println("\nUpdated Board:");
            printBoard(board);
        } else {
            System.out.println("Invalid move.");
        }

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

    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }

    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}