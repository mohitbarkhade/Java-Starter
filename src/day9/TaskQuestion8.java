package day9;

import java.util.Scanner;

public class TaskQuestion8 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Statement: ");
		
		String input = sc.nextLine();
		
		for(int i=1; i<=10; i++) {
			
			System.out.println(input);
		
		}
		
		sc.close();
	}
	
}
