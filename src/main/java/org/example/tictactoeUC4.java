package org.example;

public class tictactoeUC4 {

        static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args) {
            int slot = getUserInput();

            int row = getRow(slot);
            int col = getCol(slot);

            System.out.println("Slot: " + slot);
            System.out.println("Row index: " + row);
            System.out.println("Column index: " + col);
        }

        // UC3: Get valid input (1–9)
        static int getUserInput() {
            int slot;

            while (true) {
                System.out.print("Enter a slot number (1-9): ");

                if (scanner.hasNextInt()) {
                    slot = scanner.nextInt();

                    if (slot >= 1 && slot <= 9) {
                        return slot;
                    } else {
                        System.out.println("Enter number between 1 and 9.");
                    }
                } else {
                    System.out.println("Invalid input! Enter a number.");
                    scanner.next();
                }
            }
        }

        // UC4: Convert slot to row index
        static int getRow(int slot) {
            return (slot - 1) / 3;
        }

        // UC4: Convert slot to column index
        static int getCol(int slot) {
            return (slot - 1) % 3;
        }
    }

