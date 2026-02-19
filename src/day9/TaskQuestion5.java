package day9;

import java.util.Scanner;

public class TaskQuestion5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number: ");
		
		int num = sc.nextInt();
		
		boolean prime = true;
		
		if(num<=1) {
			prime = false;
		}else {
			for(int i=2; i<=Math.sqrt(num); i++)
				if(num % 2 == 0){
					prime = false;
					break;
				}
			if(prime) {
				System.out.println(num +" number is prime");
			}else {
				System.out.println(num +" number is not prime");
			}
		}
		sc.close();
	}
}
