package practiseForInterview;

import java.util.Map;
import java.util.stream.Collectors;

public class CountFrequency {

	public static void main(String[] args) {
		String str ="Divya is a good programmer";
		Map<Character,Long> frq  = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
		System.out.println(frq);
	}

}
