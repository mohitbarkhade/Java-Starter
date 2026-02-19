package day10;

import java.util.Scanner;

public class TaskQuestion2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String: ");
		String input = sc.nextLine();
		
		String reverse="";
		
		for(int i=input.length()-1; i>=0; i--) {
			reverse = reverse + input.charAt(i);
		}
		System.out.println("Reversed String: "+reverse);
		
		sc.close();
	}

}
