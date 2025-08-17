import java.util.Scanner;

public class ExpandedStringSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Create Scanner object
        System.out.print("Enter string (e.g., a2b3): ");
        String str = sc.nextLine();           // Read user input
        sc.close();                            // Close Scanner

        String result = "";  // Will store the expanded string

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i); // Get current character

            if (Character.isLetter(ch)) {  // If it's a letter
                // Get next character (which should be a number)
                int count = Character.getNumericValue(str.charAt(i + 1));

                // Repeat the letter 'count' times
                for (int j = 0; j < count; j++) {
                    result += ch;
                }

                i++; // Skip the number since we've processed it
            }
        }

        System.out.println("Expanded String: " + result);
    }
}