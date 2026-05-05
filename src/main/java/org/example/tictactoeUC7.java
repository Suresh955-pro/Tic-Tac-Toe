package org.example;

public class tictactoeUC7 {

        static char[][] board = new char[3][3];
        static Scanner scanner = new Scanner(System.in);
        static Random random = new Random();

        public static void main(String[] args) {

            initializeBoard();
            printBoard();

            // Computer move (UC7)
            computerMove('O');

            System.out.println("After computer move:");
            printBoard();
        }

        // Initialize board
        static void initializeBoard() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    board[i][j] = '-';
                }
            }
        }

        // Print board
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

        // Convert slot to row
        static int getRow(int slot) {
            return (slot - 1) / 3;
        }

        // Convert slot to column
        static int getCol(int slot) {
            return (slot - 1) % 3;
        }

        // Validate move
        static boolean isValidMove(int row, int col) {
            return (row >= 0 && row < 3 &&
                    col >= 0 && col < 3 &&
                    board[row][col] == '-');
        }

        // Place move
        static void placeMove(int row, int col, char symbol) {
            board[row][col] = symbol;
        }

        // ✅ UC7: Computer random move
        static void computerMove(char symbol) {
            int slot, row, col;

            while (true) {
                // Generate random slot (1–9)
                slot = random.nextInt(9) + 1;

                row = getRow(slot);
                col = getCol(slot);

                // Check validity
                if (isValidMove(row, col)) {
                    placeMove(row, col, symbol);
                    System.out.println("Computer chose slot: " + slot);
                    break;
                }
            }
        }
    }
}
