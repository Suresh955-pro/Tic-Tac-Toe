package org.example;

public class tictactoeUC6 {

        static char[][] board = new char[3][3];
        static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args) {

            initializeBoard();
            printBoard();

            int slot = getUserInput();
            int row = getRow(slot);
            int col = getCol(slot);

            if (isValidMove(row, col)) {
                placeMove(row, col, 'X');   // UC6: Place symbol
                printBoard();
            } else {
                System.out.println("Invalid move!");
            }
        }

        // UC1: Initialize board
        static void initializeBoard() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    board[i][j] = '-';
                }
            }
        }

        // Display board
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

        // UC3: Input
        static int getUserInput() {
            int slot;
            while (true) {
                System.out.print("Enter slot (1-9): ");
                if (scanner.hasNextInt()) {
                    slot = scanner.nextInt();
                    if (slot >= 1 && slot <= 9) return slot;
                } else {
                    scanner.next();
                }
                System.out.println("Invalid input!");
            }
        }

        // UC4: Mapping
        static int getRow(int slot) {
            return (slot - 1) / 3;
        }

        static int getCol(int slot) {
            return (slot - 1) % 3;
        }

        // UC5: Validation
        static boolean isValidMove(int row, int col) {
            return (row >= 0 && row < 3 &&
                    col >= 0 && col < 3 &&
                    board[row][col] == '-');
        }

        // ✅ UC6: Place move on board
        static void placeMove(int row, int col, char symbol) {
            board[row][col] = symbol;
        }
    }

