/*
 * Name: Dustin Peukert
 * Date: 3/22/26
 * Assignment: SDC230 3.2 Project - Arrays and Lists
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
            int choice = input.nextInt(); // gets menu choice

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
            num1 = UserInterface.promptUserNum(input, "\nEnter first number: ");
            num2 = UserInterface.promptUserNum(input, "Enter second number: ");
            result = Calculator.add(num1, num2);
            UserInterface.displayCalculation(num1, "+", num2, result);
            return true;
        } 
        else if (choice == 2) { // subtraction
            num1 = UserInterface.promptUserNum(input, "\nEnter first number: ");
            num2 = UserInterface.promptUserNum(input, "Enter second number: ");
            result = Calculator.subtract(num1, num2);
            UserInterface.displayCalculation(num1, "-", num2, result);
            return true;
        } 
        else if (choice == 3) { // multiplication
            num1 = UserInterface.promptUserNum(input, "\nEnter first number: ");
            num2 = UserInterface.promptUserNum(input, "Enter second number: ");
            result = Calculator.multiply(num1, num2);
            UserInterface.displayCalculation(num1, "*", num2, result);
            return true;
        } 
        else if (choice == 4) { // division
            num1 = UserInterface.promptUserNum(input, "\nEnter first number: ");
            num2 = UserInterface.promptUserNum(input, "Enter second number: ");

            if (num2 == 0) { // divide by zero check
                // just displays error and returns to menu for now
                // later implementation will hopefully move towards reprompting the user instead
                UserInterface.displayError("Division by zero is not allowed.\n"); 
            } else {
                result = Calculator.divide(num1, num2);
                UserInterface.displayCalculation(num1, "/", num2, result);
            }
            return true;
        } 
        else if (choice == 5) { // single memory submenu
            handleSingleMemory(input);
            return true;
        }
        else if (choice == 6) { // collection memory submenu
            handleCollectionMemory(input);
            return true;
        }
        else if (choice == 7) { // exit
            return false;
        } 
        else { // invalid option error display
            UserInterface.displayError("Invalid menu option.");
            return true;
        }
    }

    // method controlling single value memory
    public static void handleSingleMemory(Scanner input) {
        boolean inMenu = true;

        while (inMenu) {
            UserInterface.showSingleMemoryMenu();
            int choice = input.nextInt();

            if (choice == 1) {
                if (MemoryManager.hasSingleValue()) {
                    UserInterface.displayError("A value is already stored. Use Replace Value instead.\n");
                }
                else {
                    double value = UserInterface.promptUserNum(input, "Enter value to store: ");
                    MemoryManager.storeSingleValue(value);
                    UserInterface.displayMessage("Value stored.\n");
                }
            }
            else if (choice == 2) {
                if (MemoryManager.hasSingleValue()) {
                    UserInterface.displayMessage("Stored value: " + MemoryManager.getSingleValue() + "\n");
                }
                else {
                    UserInterface.displayError("No value stored.\n");
                }
            }
            else if (choice == 3) {
                if (MemoryManager.hasSingleValue()) {
                    MemoryManager.clearSingleValue();
                    UserInterface.displayMessage("Memory cleared.\n");
                }
                else {
                    UserInterface.displayError("No value stored.\n");
                }
            }
            else if (choice == 4) {
                if (MemoryManager.hasSingleValue()) {
                    double value = UserInterface.promptUserNum(input, "Enter new value: ");
                    MemoryManager.replaceSingleValue(value);
                    UserInterface.displayMessage("Value replaced.\n");
                }
                else {
                    UserInterface.displayError("No value is currently stored. Use Store Value first.\n");
                }
            }
            else if (choice == 5) {
                inMenu = false;
            }
            else {
                UserInterface.displayError("Invalid option.\n");
            }
        }
    }

    // method controlling collection type memory
    public static void handleCollectionMemory(Scanner input) {
        boolean inMenu = true;

        while (inMenu) {
            UserInterface.showCollectionMemoryMenu();
            int choice = input.nextInt();

            if (choice == 1) {
                if (MemoryManager.isFull()) {
                    UserInterface.displayError("Collection memory is full.\n");
                }
                else {
                    int value = UserInterface.promptUserInt(input, "Enter integer value: ");
                    MemoryManager.addValue(value);
                    UserInterface.displayMessage("Value added.\n");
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
                    int value = UserInterface.promptUserInt(input, "Enter value to remove: ");

                    if (MemoryManager.removeValue(value)) {
                        UserInterface.displayMessage("Value removed.\n");
                    }
                    else {
                        UserInterface.displayError("Value not found.\n");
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