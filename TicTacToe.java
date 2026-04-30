import java.util.Random;

public class TicTacToe {

    static char[][] board = {
        {'X', '-', '-'},
        {'-', 'O', '-'},
        {'-', '-', 'X'}
    };

    static char computerSymbol = 'O';

    public static void main(String[] args) {

        System.out.println("Board before computer move:");
        printBoard();

        computerMove();

        System.out.println("Board after computer move:");
        printBoard();
    }


    static void computerMove() {
        Random rand = new Random();
        int slot, row, col;

        while (true) {
            slot = rand.nextInt(9) + 1; // 1–9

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
        return board[row][col] == '-';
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