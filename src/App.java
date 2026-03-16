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
        // print information and welcome message
        System.out.println("Dustin Peukert: Project Week 1 User Interaction and I/O");
        System.out.println(
            "This program will ask you to input values one at a time to perform calculations."
        );

        // declare variables
        int int1;
        int int2;
        int sum;

        double flt1;
        double flt2;
        double difference;

        Scanner input = new Scanner(System.in);

        // integer operation
        System.out.println("\nOperation: Addition");

        // input values
        System.out.print("Enter first integer: ");
        int1 = input.nextInt();
        System.out.print("Enter second integer: ");
        int2 = input.nextInt();

        // calculate and output to terminal
        sum = int1 + int2;
        System.out.printf("%d + %d = %d\n", 
            int1, int2, sum
        );

        // floating point operation
        System.out.println("\nOperation: Subtraction");

        // input values
        System.out.print("Enter first float value (decimal): ");
        flt1 = input.nextDouble();
        System.out.print("Enter second float value (decimal): ");
        flt2 = input.nextDouble();

        // calculate and output to terminal
        difference = flt1 - flt2;
        System.out.printf("%.2f + %.2f = %.2f\n", 
            flt1, flt2, difference
        );

        System.out.print("\nThank you for using this calculator!");
    }
}
