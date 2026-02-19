package day10;

import java.util.Scanner;

public class TaskQuestion3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num: ");
        int num = sc.nextInt();

        int cur = 1;

        for (int row = 1; row <= num; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(cur++);
            }
            System.out.println();
        }

        sc.close();
        
    }
}
