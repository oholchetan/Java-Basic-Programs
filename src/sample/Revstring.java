package sample;

public class Revstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name="Madamn";
		
		StringBuffer sb= new StringBuffer(name);
		
		sb.reverse();
		
		String reversed= sb.toString();
		
		if(name.equalsIgnoreCase(reversed)) {
			
			System.out.println("String is Palindrome");
		}
		else
		{
			
			System.out.println("String is not Palindrome");
		}
		
		
		
		

	}

}
