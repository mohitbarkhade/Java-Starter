package day9;

public class LoopingStatement {

	public static void main(String[] args) {
		//Print number from 1 to 10
		System.out.println("For Loop");

		//int i;
		for(int i=1; i<=10; i++) {
			if(i<10) {
			System.out.print(i+",");
			}else{
				System.out.print(i);
			}
		}
		System.out.println();
		System.out.println("End of Program");

		//Print number from 1 to 10
		System.out.println("For Reverse Loop");
		int j;
		for(j=10; j>=1; j--) {
			if(j>1) {
			System.out.print(j+"-");
		}else { 
			System.out.println(j);
		}
	}
		System.out.println("End of Program");
		
		System.out.println("While Loop");
		int num1 = 10;
		while(num1<=20) {
			System.out.print(num1+" ");
			num1++;
		}
		System.out.println();
		System.out.println("End of Program");
	
		System.out.println("Do While Loop");
		//Will work at atleast once
		int num2=1;
		do {
			System.out.print(num2+' ');
			num2++;
		}while(num2<=10);
		System.out.println();
		System.out.println("End of Program");
		
		//Break and continue
		System.out.println("Break and Contiue");
		for(int i=1; i<=10; i++) {
			if(i==2) 
			continue;
			if (i==5)
				break;{
			System.out.print(i);
			}
		}
		System.out.println();
		System.out.println("End of Program");
	}
}
