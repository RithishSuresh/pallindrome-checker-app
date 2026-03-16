import java.util.Scanner;

public class PalindromeCheckerApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("   PERFORMANCE COMPARISON APP       ");
        System.out.println("====================================");

        System.out.print("Enter a word or sentence for benchmarking: ");
        String text = sc.nextLine();
        
        System.out.println("\nBenchmarking...");

        long startTime = System.nanoTime();
        checkUsingReversal(text);
        long endTime = System.nanoTime();
        long reversalTime = endTime - startTime;

        startTime = System.nanoTime();
        checkUsingTwoPointers(text);
        endTime = System.nanoTime();
        long twoPointersTime = endTime - startTime;

        System.out.println("------------------------------------");
        System.out.println("Length of text    : " + text.length());
        System.out.println("String Reversal   : " + reversalTime + " ns");
        System.out.println("Two Pointers      : " + twoPointersTime + " ns");
        System.out.println("------------------------------------");
        
        if (twoPointersTime < reversalTime) {
            System.out.println("Winner: Two Pointers (Faster by " + (reversalTime - twoPointersTime) + " ns)");
        } else if (reversalTime < twoPointersTime) {
            System.out.println("Winner: String Reversal (Faster by " + (twoPointersTime - reversalTime) + " ns)");
        } else {
            System.out.println("Tie!");
        }

        sc.close();
    }

    private static boolean checkUsingReversal(String text) {
        String processed = text.toLowerCase().replace(" ", "");
        String reversed = "";
        for (int i = processed.length() - 1; i >= 0; i--) {
            reversed += processed.charAt(i);
        }
        return processed.equals(reversed);
    }

    private static boolean checkUsingTwoPointers(String text) {
        String processed = text.toLowerCase().replace(" ", "");
        int left = 0, right = processed.length() - 1;
        while (left < right) {
            if (processed.charAt(left) != processed.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}
