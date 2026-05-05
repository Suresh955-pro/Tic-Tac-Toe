package org.example;

public class tictactoeUC10 {


        static char[][] board = {
                {'X', 'O', 'X'},
                {'X', 'O', 'O'},
                {'O', 'X', 'X'}
        };

        public static void main(String[] args) {

            if (isDraw()) {
                System.out.println("It's a Draw!");
            } else {
                System.out.println("Game is not a draw yet.");
            }
        }

        // ✅ UC10: Detect draw condition
        static boolean isDraw() {

            // Check if any cell is empty
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (board[i][j] == '-') {
                        return false; // still moves left
                    }
                }
            }

            // No empty cells → draw
            return true;
        }
    }

