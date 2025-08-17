package practiseForInterview;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class ReverseStringwithStreams {

	public static void main(String[] args) {
		String str = "Divya";
		Map<Character, Integer> m = new HashMap<>();
		for(int i=str.length()-1;i>=0;i--) {
			System.out.println(str.charAt(i));
		}
		
	  for(char c:str.toCharArray()) {
		  m.put(c, m.getOrDefault(c, 0)+1);
	  }
	  System.out.println(m);
}
}
