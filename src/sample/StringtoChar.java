package sample;

public class StringtoChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="This is java book";
		
		char arr[]= new char[20];
		
		System.out.println(str.charAt(0));
		
		str.getChars(0,14,arr, 0);
		
		System.out.println(arr);
		

	}

}
