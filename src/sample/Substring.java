package sample;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Substring {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
	   Scanner scanner= new Scanner(System.in);
	   
	   StringBuilder nameBuilder= new StringBuilder();
		
		System.out.println("Enter name");
		
		while(scanner.hasNextLine())
		{
			String line=scanner.nextLine();
			if(line.isEmpty()) {
				break;
			}
			
			nameBuilder.append(line).append("\n");
				
		}
		
		String name= nameBuilder.toString();
		
		
		System.out.println("Enter Sub-String");
		
		String substring= scanner.next();
		
		stringLength(name.toLowerCase(),substring.toLowerCase());
		
		scanner.close();

	}
	
	static void stringLength(String name,String sub) {
		
		
		if(name.contains(sub))
		{
			System.out.println("Substring " +sub +" is present in" +name);
			
		}
		else
			
		{
			
			System.out.println("Substring " +sub +" is not present in " +name);
		}
		
		
	}
	
	

}


