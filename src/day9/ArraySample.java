package day9;

import java.util.Scanner;

public class ArraySample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//int[] arr = new int[3];
		//arr[0]=10;
		//arr[1]=20;
		//arr[2]=30;
		
		//array directly can't be printed
		//System.out.println("Array address: "+arr);
		
		//need to iterate to print an array
		//using for loop
		System.out.println("Using for loop");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int size = sc.nextInt();
		int[] arr = new int[size];

        // Read elements
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Print elements
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

		//using for each
		//System.out.println("Using for each");
		//for(int num:arr) {
			//System.out.println(num);
		//}
        sc.close();
	}
}
