package day9;

import java.util.Scanner;

public class TaskQuestion7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String to get length: ");
		
		String input = sc.nextLine();
		
		System.out.println(input +" length is "+input.length());
		
		sc.close();
	}

}
