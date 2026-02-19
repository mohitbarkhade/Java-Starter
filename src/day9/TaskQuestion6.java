package day9;

import java.util.Scanner;

public class TaskQuestion6 {
    public static void main(String[] args) {
        // Declare variables
        int number;
        long factorial = 1; // Use long to handle potentially large results

        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a non-negative integer: ");
        number = scanner.nextInt();

        // Check if the number is non-negative
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            // Calculate the factorial using a for loop
            for (int i = 1; i <= number; i++) {
                factorial *= i; // Equivalent to factorial = factorial * i;
            }

            // Print the result
            System.out.println("Factorial of " + number + " is: " + factorial);
        }

        // Close the scanner
        scanner.close();
    }
}