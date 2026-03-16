import java.util.Scanner;
import java.util.Deque;
import java.util.LinkedList;

// Strategy Interface
interface PalindromeStrategy {
    boolean check(String text);
}

// Concrete Strategy 1: String Reversal
class StringReversalStrategy implements PalindromeStrategy {
    @Override
    public boolean check(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return text.equals(reversed);
    }
}

// Concrete Strategy 2: Two Pointers
class TwoPointerStrategy implements PalindromeStrategy {
    @Override
    public boolean check(String text) {
        int left = 0, right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}

// Concrete Strategy 3: Deque
class DequeStrategy implements PalindromeStrategy {
    @Override
    public boolean check(String text) {
        Deque<Character> deque = new LinkedList<>();
        for (char c : text.toCharArray()) deque.addLast(c);
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) return false;
        }
        return true;
    }
}

// Context Class
class PalindromeContext {
    private PalindromeStrategy strategy;

    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean executeStrategy(String text) {
        if (text == null || text.isBlank()) return false;
        String processed = text.toLowerCase().replace(" ", "");
        return strategy.check(processed);
    }
}

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("   STRATEGY PATTERN PALINDROME      ");
        System.out.println("====================================");

        System.out.print("Enter a word or sentence: ");
        String text = sc.nextLine();

        System.out.println("\nChoose an algorithm strategy:");
        System.out.println("1. String Reversal");
        System.out.println("2. Two Pointers");
        System.out.println("3. Deque");
        System.out.print("Your choice (1-3): ");
        int choice = sc.nextInt();

        PalindromeContext context = new PalindromeContext();

        switch (choice) {
            case 1:
                context.setStrategy(new StringReversalStrategy());
                System.out.println("Using Reversal Strategy...");
                break;
            case 2:
                context.setStrategy(new TwoPointerStrategy());
                System.out.println("Using Two Pointers Strategy...");
                break;
            case 3:
                context.setStrategy(new DequeStrategy());
                System.out.println("Using Deque Strategy...");
                break;
            default:
                System.out.println("Invalid choice, defaulting to Two Pointers.");
                context.setStrategy(new TwoPointerStrategy());
        }

        boolean isPalindrome = context.executeStrategy(text);

        if (isPalindrome) {
            System.out.println("\"" + text + "\" is a Palindrome.");
        } else {
            System.out.println("\"" + text + "\" is NOT a Palindrome.");
        }

        sc.close();
    }
}
