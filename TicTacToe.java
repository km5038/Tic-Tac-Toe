import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        char[][] board = new char[3][3];
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        // Initialize board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = '-';
            }
        }

        System.out.println("Initial Board:");
        printBoard(board);

        // Human move
        int slot = getPlayerMove(scanner);
        int row = getRow(slot);
        int col = getCol(slot);

        if (isValidMove(board, row, col)) {
            placeMove(board, row, col, 'X');
        }

        System.out.println("\nBoard After Player Move:");
        printBoard(board);

        // Computer move
        computerMove(board, random);

        System.out.println("\nBoard After Computer Move:");
        printBoard(board);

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

        return board[row][col] == '-';
    }

    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static void computerMove(char[][] board, Random random) {
        int slot;
        int row;
        int col;

        do {
            slot = random.nextInt(9) + 1; // 1-9
            row = getRow(slot);
            col = getCol(slot);

        } while (!isValidMove(board, row, col));

        placeMove(board, row, col, 'O');

        System.out.println("\nComputer selected slot: " + slot);
    }
}