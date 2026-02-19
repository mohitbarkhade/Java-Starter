package day10;

import java.util.Scanner;

public class TaskQuestion3_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner bc = new Scanner(System.in);
        System.out.print("Enter nu: ");
        int nu = bc.nextInt();
        
        int cu = 1;
        
        for (int row = nu; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                System.out.print(cu++);
            }
            System.out.println();
        }
        bc.close();
	}

}
