package practiseForInterview;

public class ReverseString {
	public static String str = "Madam";
	public static String rev = "";

	public static void main(String[] args) {
		
		char[] ch = str.toCharArray();
		for(int i=ch.length-1;i>=0;i--) {
			System.out.println(ch[i]);
			rev = rev +ch[i];	
		}
		if(str.equalsIgnoreCase(rev))
			System.out.println("Paindrome");
		else {
			System.out.println("not apalindrome");
		}

	}

}
