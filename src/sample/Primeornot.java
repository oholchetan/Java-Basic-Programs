package sample;

import java.util.Scanner;

public class Primeornot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int i;
		
		System.out.println("Enter any number");
		
		Scanner scanner= new Scanner(System.in);
		
		int num= scanner.nextInt();
		
		if(num==1) {
			
			System.out.println("Number is not Prime");
			
		}
		
		for(i=2;i<num;i++)
		{
			if(num%i==0) {
				
				System.out.println("Number is Not Prime");
				
				break;
			}
			
			System.out.println( i );
				
		}
		
		if(num==i) {
			
			System.out.println("Prime Number");
		}
		
		scanner.close();

	}
	



}
