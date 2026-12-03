package sample;

public class compareString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="CHETAN";
		
		String s2= new String("chetan");
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		if(s1.equals(s2)) {
			
			System.out.println("Strings are equal");
			
		}else {
			
			
			System.out.println("Strings are not equal");
		}
		
		
		
		
		
		

	}

}
