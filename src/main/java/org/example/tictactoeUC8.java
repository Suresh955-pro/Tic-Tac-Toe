package org.example;

public class tictactoeUC8 {

        static char[][] board = new char[3][3];
        static Scanner scanner = new Scanner(System.in);
        static Random random = new Random();

        static boolean isHumanTurn = true;
        static char humanSymbol = 'X';
        static char computerSymbol = 'O';

        public static void main(String[] args) {

            initializeBoard();
            printBoard();

            // UC8: Game loop
            while (true) {

                if (isHumanTurn) {
                    System.out.println("Your Turn:");
                    humanMove();
                } else {
                    System.out.println("Computer Turn:");
                    computerMove();
                }

                printBoard();

                // Check win
                if (checkWin(humanSymbol)) {
                    System.out.println("🎉 You Win!");
                    break;
                }

                if (checkWin(computerSymbol)) {
                    System.out.println("💻 Computer Wins!");
                    break;
                }

                // Check draw
                if (isBoardFull()) {
                    System.out.println("It's a Draw!");
                    break;
                }

                // Switch turn
                isHumanTurn = !isHumanTurn;
            }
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

        // Human move
        static void humanMove() {
            int slot, row, col;

            while (true) {
                System.out.print("Enter slot (1-9): ");

                if (scanner.hasNextInt()) {
                    slot = scanner.nextInt();

                    if (slot >= 1 && slot <= 9) {
                        row = (slot - 1) / 3;
                        col = (slot - 1) % 3;

                        if (board[row][col] == '-') {
                            board[row][col] = humanSymbol;
                            break;
                        } else {
                            System.out.println("Cell already occupied!");
                        }
                    } else {
                        System.out.println("Enter number 1–9");
                    }
                } else {
                    System.out.println("Invalid input!");
                    scanner.next();
                }
            }
        }

        // Computer move (random)
        static void computerMove() {
            int slot, row, col;

            while (true) {
                slot = random.nextInt(9) + 1;
                row = (slot - 1) / 3;
                col = (slot - 1) % 3;

                if (board[row][col] == '-') {
                    board[row][col] = computerSymbol;
                    System.out.println("Computer chose slot: " + slot);
                    break;
                }
            }
        }

        // Check win
        static boolean checkWin(char symbol) {

            // Rows & Columns
            for (int i = 0; i < 3; i++) {
                if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                        (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) {
                    return true;
                }
            }

            // Diagonals
            if ((board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
                    (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)) {
                return true;
            }

            return false;
        }

        // Check draw
        static boolean isBoardFull() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == '-') {
                        return false;
                    }
                }
            }
            return true;
        }
    }

