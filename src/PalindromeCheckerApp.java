import java.util.Scanner;

class PalindromeService {
    // Encapsulated logic for palindrome checking
    public boolean checkPalindrome(String text) {
        if (text == null || text.isBlank()) {
            return false;
        }
        
        String processed = text.toLowerCase().replace(" ", "");
        int left = 0;
        int right = processed.length() - 1;

        while (left < right) {
            if (processed.charAt(left) != processed.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("   OBJECT-ORIENTED PALINDROME       ");
        System.out.println("====================================");

        System.out.print("Enter a word or sentence: ");
        String input = sc.nextLine();

        // Create an instance of the service
        PalindromeService service = new PalindromeService();
        
        // Call the service method
        boolean isPalindrome = service.checkPalindrome(input);

        if (isPalindrome) {
            System.out.println("\"" + input + "\" is a Palindrome");
        } else {
            System.out.println("\"" + input + "\" is NOT a Palindrome");
        }

        sc.close();
    }
}
