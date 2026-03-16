import java.util.Scanner;

class ListNode {
    char val;
    ListNode next;
    ListNode(char x) { val = x; }
}

public class PalindromeCheckerApp {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("   LINKED LIST PALINDROME APP       ");
        System.out.println("====================================");

        System.out.print("Enter a word: ");
        String word = sc.nextLine().toLowerCase().replace(" ", "");

        if (word.length() == 0) {
            System.out.println("Empty input is considered a Palindrome");
            sc.close();
            return;
        }

        // Convert string to Linked List
        ListNode head = new ListNode(word.charAt(0));
        ListNode current = head;
        for (int i = 1; i < word.length(); i++) {
            current.next = new ListNode(word.charAt(i));
            current = current.next;
        }

        // Check using linked list logic (Fast and Slow Pointers)
        boolean isPalindrome = checkPalindrome(head);

        if (isPalindrome) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }

        sc.close();
    }

    private static boolean checkPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        // Find the middle
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse the second half
        ListNode secondHalf = reverseList(slow);
        ListNode firstHalf = head;

        // Compare both halves
        ListNode p1 = firstHalf;
        ListNode p2 = secondHalf;
        boolean isPal = true;

        while (p2 != null) {
            if (p1.val != p2.val) {
                isPal = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }

        // Restore list (optional but good practice)
        reverseList(secondHalf);
        return isPal;
    }

    private static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        return prev;
    }
}
