package practiseForInterview;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;

public class ReturnDigits {

	public static void main(String[] args) {
		String str = "Divya123";
		//Map transforms Each and Every element but filter keep only elements satisfy condition
//		Optional<Integer> min = str.chars().boxed().distinct().filter(Character::isDigit).map(c->c-'0').
//				sorted(Comparator.naturalOrder()).findFirst();
//		Optional<Integer> max = str.chars().boxed().distinct().filter(Character::isDigit).map(c->c-'0').
//				sorted(Comparator.reverseOrder()).findFirst();
//		System.out.println(min);
//		System.out.println(max);
		
		
		Optional<Integer> min = str.chars().boxed().distinct().filter(Character::isDigit).map(c->c-'0').sorted(Comparator.naturalOrder()).findFirst();
		System.out.println(min);
}
}
