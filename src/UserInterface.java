/*
 * Name: Dustin Peukert
 * Date: 3/22/26
 * Assignment: SDC230 3.2 Project - Arrays and Lists
 * 
 * UserInterface class.
 * This class contains functions for prompting user input and printing
 * various strings like welcome messages, menu, errors, and results
*/

import java.util.Scanner;

public class UserInterface {
    public static void printHeader() {
        System.out.println("Dustin: Project Week 3 - Java Calculator\n");
    }

    public static void printWelcome() {
        System.out.println("Welcome to Dustin's Java Calculator.");
        System.out.println("Select an operation from the menu.\n");
    }

    public static void showMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Single Memory");
        System.out.println("6. Collection Memory");
        System.out.println("7. Quit");
        System.out.print("Enter your choice: ");
    }

    public static void showSingleMemoryMenu() {
        System.out.println("\n--- Single Memory Menu ---");
        System.out.println("1. Store value");
        System.out.println("2. Retrieve value");
        System.out.println("3. Clear value");
        System.out.println("4. Replace value");
        System.out.println("5. Return to main menu");
        System.out.print("Enter your choice: ");
    }

    public static void showCollectionMemoryMenu() {
        System.out.println("\n--- Collection Memory Menu ---");
        System.out.println("1. Add value");
        System.out.println("2. Display all values");
        System.out.println("3. Display count");
        System.out.println("4. Remove value");
        System.out.println("5. Sum values");
        System.out.println("6. Average values");
        System.out.println("7. Difference of first and last");
        System.out.println("8. Return to main menu");
        System.out.print("Enter your choice: ");
    }

    // prompts for user input and returns value
    public static double promptUserNum(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.nextDouble();
    }

    //same as prior method but specifically for int
    public static int promptUserInt(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.nextInt();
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

    // displays general messages passed into the method
    public static void displayMessage(String message) {
        System.out.println(message);
    }

    public static void printClosing() {
        System.out.println("Thank you for using the calculator.");
    }
}