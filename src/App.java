/*
 * Name: Dustin Peukert
 * Date: 3/15/26
 * Assignment: SDC230 2.2 Project: Software Design and Control Statements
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
        else if (choice == 5) { // exit
            return false;
        } 
        else { // invalid option error display
            UserInterface.displayError("Invalid menu option.");
            return true;
        }
    }
}