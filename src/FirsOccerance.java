import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class FirsOccerance {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a sentence:");
		String sentence = sc.nextLine();
		String[] s = sentence.split("\\s+");
		Set<String> uniqueWords = new LinkedHashSet<>();
		for(String s1:s) {
			uniqueWords.add(s1);
		}
		
		String result = String.join(" ", uniqueWords);
		System.out.println("Selentence with out duplicates");
		System.out.println(result);
		sc.close();
	}

}
