package day10;

import java.util.Scanner;

public class TaskQuestion1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String: ");
		String input = sc.next();
		
		String reverse="";
		
		for(int i=input.length()-1; i>=0; i--) {
			reverse = reverse + input.charAt(i);
		}
		System.out.println("Reversed String: "+reverse);
		
		if(input.equals(reverse)) {
			System.out.println("String is Palindrome");
		}else {
			System.out.println("String is NOT Palindrome");
		}
		
		sc.close();
		
	}

}
