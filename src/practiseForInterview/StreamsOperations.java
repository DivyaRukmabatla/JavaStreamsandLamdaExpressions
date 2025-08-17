package practiseForInterview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamsOperations {

	public static void main(String[] args) {
		String[] s = {"Divya","Sowmya","Krishna"};
		String str = "apple";
		Arrays.stream(s).filter(s1->s1.startsWith("S")).forEach(System.out::println);;
	    Set<Character> ss = str.chars().mapToObj(c->(char)c).sorted(Comparator.naturalOrder()).collect(Collectors.toSet());
	    System.out.println(ss);
	    //Frequency of charecters

	}

}
