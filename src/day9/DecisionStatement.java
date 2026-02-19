package day9;

public class DecisionStatement {

	public static void main(String[] args) {
		//Simple if
		int age=16;
		
		if(age>18) {
		System.out.println("You can vote");
		}
		System.out.println("End of if statement");
	
		//if else
		if(age>18) {
			System.out.println("You can vote");
		}else {
			System.out.println("You can't vote");
		}	
		System.out.println("End of if else statement");
		
		//if else if ladder
		//age to 18 or 15 and above
		if(age>18) {
			System.out.println("You can vote");
		}else if (age>=15) {
			System.out.println("Can consider");
		}else {
			System.out.println("You can't vote");
		}
		System.out.println("End of if else if ladder");
		
		//Nested if
		int num1=10;		
		if(num1>0) {
			if(num1 % 2 == 0) {
				System.out.println("Numbers are Even");
			}else {
				System.out.println("Odd number");
			}
		}else {
				System.out.println("condition failed");
			}
		System.out.println("End of Nested if");
		
		int DayOfWeek = 0;
		Object DayName = null;
		
		//Can also make character by using "char DayOfWeek = 'a' and case a,b,c"
		switch(DayOfWeek) {
		
		case 1:
			DayName = "Monday";
		break;
			
		case 2:
			DayName = "Tuesday";
		break;
		
		case 3:
			DayName ="Wednesday";
		break;
		
		default:
			DayName = "Unknown";
		break;
		}
		System.out.println(DayName);
		
		System.out.println("End of Switch case");
		}
	}

