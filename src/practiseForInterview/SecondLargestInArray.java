package practiseForInterview;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondLargestInArray {

	public static void main(String[] args) {
		
               
      //If we we using List<Integer> no need to unbox it as it already have Auto-boxing converts int → Integer).
	 //but int[] i ={1,2,3,4}; need  boxed method but memory efficient so i use this one
		int[] i = {1,2,3,4,5,8,2,3};
		
	    int SecondLargest = Arrays.stream(i).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow();
	    System.out.println(SecondLargest);
	    
	    String str ="Apple";
	    if(str.chars().boxed().distinct().count()==str.length()) {
	    	System.out.println("no duplicates");
	    }else {
	    	System.out.println("duplicates");
	    }
	}

}
