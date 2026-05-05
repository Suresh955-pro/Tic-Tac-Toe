package org.example;

public class tictactoeUC5 {


        static char[][] board = new char[3][3];
        static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args) {

            initializeBoard();

            int slot = getUserInput();

            int row = getRow(slot);
            int col = getCol(slot);

            // Validate move
            if (isValidMove(row, col)) {
                System.out.println("Valid move! You can place your symbol.");
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }

        // Initialize board with '-'
        static void initializeBoard() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    board[i][j] = '-';
                }
            }
        }

        // UC3: Get user input
        static int getUserInput() {
            int slot;
            while (true) {
                System.out.print("Enter slot (1-9): ");
                if (scanner.hasNextInt()) {
                    slot = scanner.nextInt();
                    if (slot >= 1 && slot <= 9) {
                        return slot;
                    }
                } else {
                    scanner.next();
                }
                System.out.println("Invalid input! Enter 1–9.");
            }
        }

        // UC4: Convert slot to row
        static int getRow(int slot) {
            return (slot - 1) / 3;
        }

        // UC4: Convert slot to column
        static int getCol(int slot) {
            return (slot - 1) % 3;
        }

        // UC5: Validate move
        static boolean isValidMove(int row, int col) {

            // Check bounds (0–2)
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                return false;
            }

            // Check if cell is empty
            if (board[row][col] != '-') {
                return false;
            }

            return true;
        }
    }

