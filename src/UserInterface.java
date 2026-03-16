/*
 * Name: Dustin Peukert
 * Date: 3/15/26
 * Assignment: SDC230 2.2 Project: Software Design and Control Statements
 * 
 * UserInterface class.
 * This class contains functions for prompting user input and printing
 * various strings like welcome messages, menu, errors, and results
*/

import java.util.Scanner;

public class UserInterface {
    public static void printHeader() {
        System.out.println("Dustin: Project Week 2 - Java Calculator\n");
    }

    public static void printWelcome() {
        System.out.println("Welcome to Dustin's Java Calculator.");
        System.out.println("Select an operation from the menu.\n");
    }

    public static void showMenu() {
        System.out.println("1. Add\n2. Subtract\n3. Multiply\n4. Divide\n5. Quit");
        System.out.print("Enter your choice: ");
    }

    // prompts for user input and returns value
    public static double promptUserNum(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.nextDouble();
    }

    // displays calculation in standard format
    // in a later phase I'd like to try and change the display format
    // to be variable depending on how many non-zero values are in the decimal
    public static void displayCalculation(double num1, String operation, double num2, double result) {
        System.out.printf("%.2f %s %.2f = %.2f\n\n",
            num1, operation, num2, result
        );
    }

    // displays passed error message in a standard format
    public static void displayError(String message) {
        System.out.printf("Error: %s\n", message);
    }

    public static void printClosing() {
        System.out.println("Thank you for using the calculator.");
    }
}