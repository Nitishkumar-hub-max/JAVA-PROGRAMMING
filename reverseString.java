import java.util.*;

public class reverseString {

    public static String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);      // mutable copy of the string

        for (int i = 0; i < s.length() / 2; i++) {
            int front = i;
            int end = s.length() - 1 - i;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(end);

            sb.setCharAt(front, backChar);
            sb.setCharAt(end, frontChar);
        }

        return sb.toString();                         // convert back to String
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.nextLine();
        sc.close();

        System.out.println("Reversed: " + reverse(s));
    }
}