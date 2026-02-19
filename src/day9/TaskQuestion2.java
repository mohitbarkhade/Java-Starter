package day9;

import java.util.Scanner;

public class TaskQuestion2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Question 2");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int num = sc.nextInt();
		if(num % 2 == 0) {
			System.out.println("Even");
		}else {
			System.out.println("Odd");
		}
		sc.close();
	}
}
