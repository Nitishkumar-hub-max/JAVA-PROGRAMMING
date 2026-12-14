import java.util.*;

public class ReverseRecursion {

    public static String reverse(String s) {
        if (s.length() == 0) {                                   // base case
            return "";
        }
        return s.charAt(s.length() - 1)                          // last character
               + reverse(s.substring(0, s.length() - 1));        // reverse of the rest
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        sc.close();

        System.out.println("Reversed: " + reverse(s));
    }
}