import java.util.Scanner;

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("   RECURSIVE PALINDROME APP         ");
        System.out.println("====================================");

        System.out.print("Enter a word: ");
        String word = sc.nextLine().toLowerCase().replace(" ", "");

        boolean isPalindrome = checkPalindromeRecursive(word, 0, word.length() - 1);

        if (isPalindrome) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }

        sc.close();
    }

    private static boolean checkPalindromeRecursive(String str, int left, int right) {
        // Base condition: if pointers cross, it's a palindrome
        if (left >= right) {
            return true;
        }
        // Base condition: if characters at pointers don't match, it's not a palindrome
        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }
        // Recursive call moving pointers inward
        return checkPalindromeRecursive(str, left + 1, right - 1);
    }
}
