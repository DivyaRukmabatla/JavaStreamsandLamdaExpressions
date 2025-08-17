package practiseForInterview;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class CountCharacterFrequencyWithHashMap {

	public static void main(String[] args) {
		String str = "divya is a programmer";
		//If we give capital Divya then even we give treemap still D prints before a becase it is capital
		Map<Character, Integer> freq = new TreeMap();
		for(char c:str.toCharArray()) {
			if(c!=' ') {
				freq.put(c, freq.getOrDefault(c, 0)+1);
			}

		}
		System.out.println(freq);


}
}