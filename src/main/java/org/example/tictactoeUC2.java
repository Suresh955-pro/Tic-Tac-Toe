package org.example;

public class tictactoeUC2 {




        static boolean isHumanTurn;
        static char humanSymbol;
        static char computerSymbol;

        public static void main(String[] args) {
            tossAndAssignSymbols();
            displayTossResult();
        }

        // Toss logic to decide first player and assign symbols
        static void tossAndAssignSymbols() {
            Random random = new Random();

            // Generate 0 or 1 randomly
            int toss = random.nextInt(2);

            if (toss == 0) {
                isHumanTurn = true;
                humanSymbol = 'X';
                computerSymbol = 'O';
            } else {
                isHumanTurn = false;
                humanSymbol = 'O';
                computerSymbol = 'X';
            }
        }

        // Display result of toss
        static void displayTossResult() {
            if (isHumanTurn) {
                System.out.println("Human wins the toss and will play first!");
            } else {
                System.out.println("Computer wins the toss and will play first!");
            }

            System.out.println("Human Symbol: " + humanSymbol);
            System.out.println("Computer Symbol: " + computerSymbol);
        }
    }

