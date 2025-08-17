package practiseForInterview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicatesFromtArray {

	public static void main(String[] args) {
//		Set<Integer> set = new HashSet<>();
//		List<Integer> arr = Arrays.asList(1,2,3,4,4);
//		for(int n:arr) {
//			set.add(n);
//		}
//		System.out.println(set);

        int[] n = {1,2,4,3,2};
        System.out.println(Arrays.stream(n).boxed().distinct().sorted(Comparator.naturalOrder()).collect(Collectors.toList()));
	    String str = "Apple";
	    if(str.chars().distinct().count()==str.length()) {
	    	System.out.println("No Duplicates");
	    }else {
	    	System.out.println("Found Duplicates");
	    }
	    
	}

}
