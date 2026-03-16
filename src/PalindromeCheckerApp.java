import java.util.Scanner;

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("   CASE & SPACE IGNORED APP         ");
        System.out.println("====================================");

        System.out.print("Enter a word or sentence: ");
        String str = sc.nextLine();

        // Normalize string: Remove all non-alphanumeric characters and convert to lowercase
        String processed = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        boolean isPalindrome = true;
        int left = 0;
        int right = processed.length() - 1;

        while (left < right) {
            if (processed.charAt(left) != processed.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("Original String : " + str);
        System.out.println("Processed String: " + processed);

        if (isPalindrome) {
            System.out.println("\"" + str + "\" is a Palindrome");
        } else {
            System.out.println("\"" + str + "\" is NOT a Palindrome");
        }

        sc.close();
    }
}
