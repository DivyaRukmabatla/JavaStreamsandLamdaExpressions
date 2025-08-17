import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Anagram {
	public static boolean AreAnagram(String str1,String str2) {
		str1 = str1.replaceAll("\\s", "").toLowerCase();
		str2 = str2.replaceAll("\\s", "").toLowerCase();
//		if(str1.length()!=str2.length()) {
//			return false;
//		}
//		char[] ch1 = str1.toCharArray();
//		char[] ch2 = str2.toCharArray();
//		Arrays.sort(ch1);
//		Arrays.sort(ch2);
//		return Arrays.equals(ch1, ch2);
		
return str1.chars().sorted().boxed().collect(Collectors.toList())
		.equals
		(str2.chars().sorted().boxed().collect(Collectors.toList()));
		
		
	}
	public static void main(String[] args) {
		System.out.println(AreAnagram("Silent", "Listen"));
		
		
	}
     

}
