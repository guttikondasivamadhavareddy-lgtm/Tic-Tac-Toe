import java.util.Scanner;
import java.util.Random;

public class TicTacToe {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    static char humanSymbol = 'X';
    static char computerSymbol = 'O';
    static boolean isHumanTurn = true;

    public static void main(String[] args) {

        while (true) {   // UC8: Game Loop

            printBoard();

            if (isHumanTurn) {
                System.out.println("Human Turn");
                humanMove();
            } else {
                System.out.println("Computer Turn");
                computerMove();
            }

            // UC9: Check Win (IMPORTANT CHANGE)
            if (checkWin(board, isHumanTurn ? humanSymbol : computerSymbol)) {
                printBoard();
                if (isHumanTurn) {
                    System.out.println("Human Wins!");
                } else {
                    System.out.println("Computer Wins!");
                }
                break;
            }

            // UC10 (already in your code)
            if (checkDraw()) {
                printBoard();
                System.out.println("Game Draw!");
                break;
            }

            isHumanTurn = !isHumanTurn;
        }
    }

    static void humanMove() {
        Scanner sc = new Scanner(System.in);
        int slot, row, col;

        while (true) {
            System.out.print("Enter slot (1-9): ");
            slot = sc.nextInt();

            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            if (isValidMove(row, col)) {
                board[row][col] = humanSymbol;
                break;
            } else {
                System.out.println("Invalid move, try again.");
            }
        }
    }

    static void computerMove() {
        Random rand = new Random();
        int slot, row, col;

        while (true) {
            slot = rand.nextInt(9) + 1;

            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            if (isValidMove(row, col)) {
                board[row][col] = computerSymbol;
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }

    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == '-';
    }

    // ✅ UC9 (Properly separated)
    static boolean checkWin(char[][] board, char symbol) {

        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol &&
                board[i][1] == symbol &&
                board[i][2] == symbol) return true;

            if (board[0][i] == symbol &&
                board[1][i] == symbol &&
                board[2][i] == symbol) return true;
        }

        // Diagonals
        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol) return true;

        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol) return true;

        return false;
    }

    static boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }

    static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
}