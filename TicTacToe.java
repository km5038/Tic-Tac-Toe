import java.util.Random;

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

        // Toss to decide first player
        Random random = new Random();
        int tossResult = random.nextInt(2); // 0 or 1

        String currentPlayer;
        char currentSymbol;
        char otherSymbol;

        if (tossResult == 0) {
            currentPlayer = "Player 1";
            currentSymbol = 'X';
            otherSymbol = 'O';
        } else {
            currentPlayer = "Computer";
            currentSymbol = 'X';
            otherSymbol = 'O';
        }

        System.out.println("\nToss Result:");
        System.out.println(currentPlayer + " starts first!");
        System.out.println(currentPlayer + " gets symbol: " + currentSymbol);
        System.out.println("Other player gets symbol: " + otherSymbol);
    }

    public static void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}