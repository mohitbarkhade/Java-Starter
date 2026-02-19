package day10;

import java.util.Scanner;

public class TaskQuestion4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num: ");
        int n = sc.nextInt();
        
        for(int i=0; i<n; i++) {
        	for(int j=0; j<n; j++) {
        		if(i==j || i+j==n-1) {
        			System.out.print("*");
        		}else {
        			System.out.print(" ");
        		}
        	}
        	System.out.println();
        }
        sc.close();
	}

}
