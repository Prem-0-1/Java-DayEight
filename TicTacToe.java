import java.util.Scanner;

public class TicTacToe {

    static char[] board = {
            '1','2','3',
            '4','5','6',
            '7','8','9'
    };

    static char currentPlayer = 'X';

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean gameOver = false;

        System.out.println("=== TIC TAC TOE GAME ===");

        while (!gameOver) {

            printBoard();

            System.out.print("Player " + currentPlayer + 
                             ", enter slot number (1-9): ");
            int choice = sc.nextInt();

            if (choice < 1 || choice > 9) {
                System.out.println("Invalid slot! Try again.");
                continue;
            }

            // Check if slot already taken
            if (board[choice - 1] == 'X' || 
                board[choice - 1] == 'O') {
                System.out.println("Slot already taken! Try again.");
                continue;
            }

            // Place mark
            board[choice - 1] = currentPlayer;

            // Check winner
            if (checkWinner()) {
                printBoard();
                System.out.println("🎉 Player " + currentPlayer + " wins!");
                gameOver = true;
            }
            else if (isBoardFull()) {
                printBoard();
                System.out.println("Game Draw!");
                gameOver = true;
            }
            else {
                switchPlayer();
            }
        }

        sc.close();
    }

    // Print board
    public static void printBoard() {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---|---|---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---|---|---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    // Switch player
    public static void switchPlayer() {
        if (currentPlayer == 'X')
            currentPlayer = 'O';
        else
            currentPlayer = 'X';
    }

    // Check winner
    public static boolean checkWinner() {

        // Rows
        if (board[0]==board[1] && board[1]==board[2]) return true;
        if (board[3]==board[4] && board[4]==board[5]) return true;
        if (board[6]==board[7] && board[7]==board[8]) return true;

        // Columns
        if (board[0]==board[3] && board[3]==board[6]) return true;
        if (board[1]==board[4] && board[4]==board[7]) return true;
        if (board[2]==board[5] && board[5]==board[8]) return true;

        // Diagonals
        if (board[0]==board[4] && board[4]==board[8]) return true;
        if (board[2]==board[4] && board[4]==board[6]) return true;

        return false;
    }

    // Check draw
    public static boolean isBoardFull() {
        for (int i = 0; i < 9; i++) {
            if (board[i] != 'X' && board[i] != 'O')
                return false;
        }
        return true;
    }
}
