package day9;

import java.util.Scanner;

public class TaskQuestion9 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Age: ");
		
		int age = sc.nextInt();

        if (age < 18) {
            System.out.println("You are a Child.");
        } else if (age >= 18 && age <= 50) {
            System.out.println("You are an Adult.");
        } else if (age > 50) {
            System.out.println("You are a Senior Citizen.");
        } else {
            System.out.println("Invalid age entered.");
        }
	
		sc.close();
	}
	
}
