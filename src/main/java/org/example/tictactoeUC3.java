package org.example;

public class tictactoeUC3 {


        static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args) {
            int slot = getUserInput();
            System.out.println("You selected slot: " + slot);
        }

        // Method to accept user input (1–9)
        static int getUserInput() {
            int slot;

            while (true) {
                System.out.print("Enter a slot number (1-9): ");

                // Check if input is integer
                if (scanner.hasNextInt()) {
                    slot = scanner.nextInt();

                    // Validate range
                    if (slot >= 1 && slot <= 9) {
                        return slot;   // valid input
                    } else {
                        System.out.println("Invalid input! Enter number between 1 and 9.");
                    }
                } else {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.next(); // clear invalid input
                }
            }
        }
    }

