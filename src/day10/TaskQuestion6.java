package day10;

import java.util.Scanner;

public class TaskQuestion6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of the month: ");
        int month = sc.nextInt();
        
        System.out.print("Enter Room rent: ");
        double rent = sc.nextInt();
        
        System.out.print("Enter number of days spent: ");
        int days = sc.nextInt();
        
        double totalTarif;
        
        switch(month) {

        case 4:  // April
        case 5:  // May
        case 6:  // June
        case 11: // November
        case 12: // December
        	
            // Peak season: 20% increase
        	totalTarif = rent * 1.20 * days;
        	break;
        	
        default:
        	totalTarif = rent * days;
        
        }
        
        System.out.printf("%.2f", totalTarif);
        sc.close();
	}
}
