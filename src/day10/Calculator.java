package day10;

import java.util.Scanner;

public class Calculator {
	
	//static Variables]	
	static int num1;
	static int num2;
	static int result;
	
	//Method 
	public void add() {
		result = num1+num2;
		System.out.println("Addtion value is "+result);
	}

	public int sub() {
		result = num1-num2;
		return result;
	}
	
	public static void mul() {
		result = num1*num2;
		System.out.println("The value of multiply is: "+result);
	}
	
	public void div(int a, int b) {
		// a and b is a local variable and can be accessed only inside this method
		result = a/b;
		System.out.println("The value for division is: "+result);
	}
	
	public void addthis(int num1, int num2) {
		//by using this keyword we can access instance variable.
		this.num1 = num1;
		this.num2 = num2;
		result = num1+num2;
	}
	
	public static void main(String[] args) {
		Calculator obj = new Calculator();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1: ");
		obj.num1=sc.nextInt();
		System.out.println("Enter num2: ");
		obj.num2=sc.nextInt();
		
		obj.add();
		
		int res = obj.sub();
		System.out.println("The sub value is: "+res);

		//If the static variable are present in the same class 
		//then no need to add class name and can be called directly
		//not need to do like below
		//normal methods can be called by creating a object
		//while static method can be called by class name
		Calculator.mul();
		mul();
		//value for local variable can be passed like this 
		//obj.div(30, 2);
		//storing it string it some where taking from user and then passing
		System.out.println("Enter number to to div: ");
		int n1 = sc.nextInt();
		System.out.println("Enter number you want to div by: ");
		int n2 = sc.nextInt();
		obj.div(n1, n2);
		sc.close();
	}
}
