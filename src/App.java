/*
 * Name: Dustin Peukert
 * Date: 4/3/26
 * Assignment: SDC230 5.2 Project - Arrays and Lists
 * 
 * Main application program class.
 * In this application we will print a header and welcome message,
 * display a menu of basic mathematical operations, and allow the
 * user to select an operation to perform. The program will ask
 * for numeric input, perform the calculation, and display the result.
 * The menu will repeat until the user chooses to quit, after which
 * a closing message will be printed.
*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // create scanner and initialize boolean variable
        Scanner input = new Scanner(System.in);
        boolean running = true;

        UserInterface.printHeader();
        UserInterface.printWelcome();

        while (running) { // main calculator loop, runs while true
            UserInterface.showMenu();
            int choice = 0;

            try {
                choice = input.nextInt(); // attempts to collect menu choice from user
            }
            catch (java.util.InputMismatchException e) { // if wrong input type, notifies user and clears input value
                UserInterface.displayError("Invalid menu choice. Enter a number.");
                input.nextLine();
                continue; // skips to beginning of next loop
            }
            // processes menu choice and returns boolean to determine run status
            running = processMenuChoice(choice, input);
        }

        UserInterface.printClosing(); // closing message
        input.close(); // close scanner
    }

    public static boolean processMenuChoice(int choice, Scanner input) {
        // initialize variables
        double num1;
        double num2;
        double result;

        if (choice == 1) { // addition
            boolean valid = false;

            while (!valid) {
                try {
                    num1 = UserInterface.promptUserNum(input, "\nEnter first number: ");
                    num2 = UserInterface.promptUserNum(input, "Enter second number: ");

                    result = Calculator.add(num1, num2);
                    UserInterface.displayCalculation(num1, "+", num2, result);

                    valid = true;
                }
                catch (java.util.InputMismatchException e) {
                    UserInterface.displayError("Invalid input. Please enter numbers only.");
                    input.nextLine();
                }
            }

            return true;
        }
        else if (choice == 2) { // subtraction
            boolean valid = false;

            while (!valid) {
                try {
                    num1 = UserInterface.promptUserNum(input, "\nEnter first number: ");
                    num2 = UserInterface.promptUserNum(input, "Enter second number: ");

                    result = Calculator.subtract(num1, num2);
                    UserInterface.displayCalculation(num1, "-", num2, result);

                    valid = true;
                }
                catch (java.util.InputMismatchException e) {
                    UserInterface.displayError("Invalid input. Please enter numbers only.");
                    input.nextLine();
                }
            }

            return true;
        }
        else if (choice == 3) { // multiplication
            boolean valid = false;

            while (!valid) {
                try {
                    num1 = UserInterface.promptUserNum(input, "\nEnter first number: ");
                    num2 = UserInterface.promptUserNum(input, "Enter second number: ");

                    result = Calculator.multiply(num1, num2);
                    UserInterface.displayCalculation(num1, "*", num2, result);

                    valid = true;
                }
                catch (java.util.InputMismatchException e) {
                    UserInterface.displayError("Invalid input. Please enter numbers only.");
                    input.nextLine();
                }
            }

            return true;
        }
        else if (choice == 4) { // division
            boolean valid = false;

            while (!valid) {
                try {
                    num1 = UserInterface.promptUserNum(input, "\nEnter first number: ");
                    num2 = UserInterface.promptUserNum(input, "Enter second number: ");

                    if (num2 == 0) {
                        throw new ArithmeticException("Division by zero is not allowed.");
                    }

                    result = Calculator.divide(num1, num2);
                    UserInterface.displayCalculation(num1, "/", num2, result);

                    valid = true;
                } 
                catch (ArithmeticException e) {
                    UserInterface.displayError(e.getMessage() + "\n");
                } 
                catch (java.util.InputMismatchException e) {
                    UserInterface.displayError("Invalid input. Please enter numbers only.");
                    input.nextLine();
                }
            }

            return true;
        }
        else if (choice == 5) { // collection memory submenu
            handleCollectionMemory(input);
            return true;
        }
        else if (choice == 6) { // exit
            return false;
        } 
        else { // invalid option error display
            UserInterface.displayError("Invalid menu option.");
            return true;
        }
    }

    // method controlling collection type memory
    public static void handleCollectionMemory(Scanner input) {
        boolean inMenu = true;

        while (inMenu) {
            UserInterface.showCollectionMemoryMenu();
            int choice = 0;

            try {
                choice = input.nextInt();
            }
            catch (java.util.InputMismatchException e) {
                UserInterface.displayError("Invalid menu option. Enter a number.");
                input.nextLine();
                continue;
            }

            if (choice == 1) {
                if (MemoryManager.isFull()) {
                    UserInterface.displayError("Collection memory is full.");
                }
                else {
                    try {
                        int value = UserInterface.promptUserInt(input, "Enter integer value: ");
                        MemoryManager.addValue(value);
                        UserInterface.displayMessage("Value added.\n");
                    }
                    catch (java.util.InputMismatchException e) {
                        UserInterface.displayError("Invalid input. Please enter integers only.");
                        input.nextLine();
                    }
                }
            }
            else if (choice == 2) {
                if (MemoryManager.isEmpty()) {
                    UserInterface.displayError("No values stored.\n");
                }
                else {
                    UserInterface.displayMessage("Stored values:");
                    for (int i = 0; i < MemoryManager.getCount(); i++) {
                        UserInterface.displayMessage(MemoryManager.getValueAt(i) + "");
                    }
                    System.out.println();
                }
            }
            else if (choice == 3) {
                UserInterface.displayMessage("Count: " + MemoryManager.getCount() + "\n");
            }
            else if (choice == 4) {
                if (MemoryManager.isEmpty()) {
                    UserInterface.displayError("No values stored.\n");
                }
                else {
                    try {
                        int value = UserInterface.promptUserInt(input, "Enter value to remove: ");

                        if (MemoryManager.removeValue(value)) {
                            UserInterface.displayMessage("Value removed.\n");
                        }
                        else {
                            UserInterface.displayError("Value not found.\n");
                        }
                    }
                    catch (java.util.InputMismatchException e) {
                        UserInterface.displayError("Invalid input. Please enter integers only.");
                        input.nextLine();
                    }
                }
            }
            else if (choice == 5) {
                UserInterface.displayMessage("Sum: " + MemoryManager.getSum() + "\n");
            }
            else if (choice == 6) {
                if (MemoryManager.isEmpty()) {
                    UserInterface.displayError("No values stored.\n");
                }
                else {
                    UserInterface.displayMessage("Average: " + MemoryManager.getAverage() + "\n");
                }
            }
            else if (choice == 7) {
                if (MemoryManager.getCount() < 2) {
                    UserInterface.displayError("At least two values are needed.\n");
                }
                else {
                    UserInterface.displayMessage("Difference: " + MemoryManager.getFirstLastDifference() + "\n");
                }
            }
            else if (choice == 8) {
                inMenu = false;
            }
            else {
                UserInterface.displayError("Invalid option.\n");
            }
        }
    }
}