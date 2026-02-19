package day9;

import java.util.Scanner;

public class TaskQuestion10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number: ");
		int num = sc.nextInt();

		if(num==0) {
			System.out.println("Number of digit: 1");
		}else{
			int count=0;
				while(num>0) {
					num/=10;
					count++;
				}
		System.out.println("Number of digit: "+count);
		}
		sc.close();
	}

}
