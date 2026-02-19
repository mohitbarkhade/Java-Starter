package day9;

import java.util.Scanner;

public class TaskQuestion4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Num1: ");
		int a = sc.nextInt();
		System.out.println("Enter Num2: ");
		int b = sc.nextInt();
		
		System.out.println("Before Swapping");
		System.out.println("Num1 = "+a);
		System.out.println("Num2 = "+b);
		
		int temp = a;
		a = b;
		b = temp;
		
		System.out.println("Before Swapping");
		System.out.println("Num1 = "+a);
		System.out.println("Num2 = "+b);
		
		sc.close();
	}

}
