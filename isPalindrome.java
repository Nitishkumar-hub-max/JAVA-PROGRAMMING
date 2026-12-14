import java.util.Scanner;

public class isPalindrome {

    public static boolean checkIsPalindrome(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            int front = i;
            int end = s.length() - 1 - i;

            char frontChar = s.charAt(front);
            char endChar = s.charAt(end);

            if (frontChar != endChar) {
                return false;          // mismatch found, so it is not a palindrome
            }
        }
        return true;                   // no mismatch, so it is a palindrome
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        sc.close();

        if (checkIsPalindrome(s)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}