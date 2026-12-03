package sample;

import java.util.Scanner;

public class Stringb {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuffer sb= new StringBuffer();
		
		Scanner scanner= new Scanner(System.in);
		
		System.out.println("Enter First name");
		
		String first= scanner.nextLine();
				
		System.out.println("Enter Last name");
		
		String last= scanner.nextLine();
		
		System.out.println("Enter Middle name");
		
		String middle= scanner.nextLine();
		
		sb.append(first);
		
		sb.append(" ");
		
		sb.append(last);
		
		int n=last.length();
		
		sb.insert(n+1,middle);
		
		System.out.println(sb);

	}

}
