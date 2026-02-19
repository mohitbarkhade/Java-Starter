package day9;

import java.util.Scanner;

public class TaskQuestion3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


        Scanner sc = new Scanner(System.in);

        char start = sc.next().charAt(0);
        char end = sc.next().charAt(0);
        if(end < start) {
        	System.out.println("Starting letter should be before ending letter");
        }else{for(char ch = start;  ch <=end; ch++) 
        System.out.print(ch);
        }
        sc.close();
	}
}
