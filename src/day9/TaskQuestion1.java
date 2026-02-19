package day9;

import java.util.Scanner;

public class TaskQuestion1 {

	public static void main(String[] args) {
		// https://docs.google.com/document/d/1DTg7bRXBlELiKjtESzd5AOHnV0NYmeQjy13yClVtpQA/edit#heading=h.axkrdw7rmylk
		System.out.println("Question 1");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter all Numbers: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int d = sc.nextInt();
		int sum1 = a+b;
		int sum2 = c+d;
		if(sum1>sum2) {
		System.out.println("Sum of a and b is greater than sum of c and d");
		}else if (sum2>sum1){
			System.out.println("Sum of c and d is greater than sum of a and b");
		}else {
			System.out.println("Both sums are equal.");
		}
		sc.close();
	}
}
