package sample;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class searchForString {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		
		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Enter how many Strings");
		
		int n= Integer.parseInt(br.readLine());
		
		String[] str= new String[n];
		
		for(int i=0;i<str.length;i++) {
			
			
			System.out.println("Enter a String");
			
			str[i]=br.readLine();
			
			
		}
		
		System.out.println("Enter a string to search");
		
		String target= br.readLine();
		
		boolean found=false;
		
		for(int i=0;i<n;i++) {
			
			
			if(target.equalsIgnoreCase(str[i])) {
				
				
				System.out.println(target +"found at position" +i+1);
				
				found=true;
			}
		
		
		}
		
		if(!found)
		{
			
			System.out.println("Target not found");
		}
	
		

	}

}
