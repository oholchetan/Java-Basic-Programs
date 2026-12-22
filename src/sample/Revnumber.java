package sample;

import java.util.Scanner;

public class Revnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int rev=0;
		int num,r,a;
		
		System.out.println("Enter any number");
		
		Scanner sc= new Scanner(System.in);
		
		num= sc.nextInt();
		
		while(num>0) {
			
			
			r=num%10;
			
			System.out.println(r);
			
			rev=rev*10+r;
			
			System.out.println(rev);
			
			num=num/10;
			
			System.out.println(num);
			
			
			
			
			
		}
		
		System.out.println("Reversed number is" +rev);
		
		
		
		
		
		

	}

}
