import java.util.*;

public class factorial {

    public static int findFactorial(int n) {      // int, not boolean
        if (n == 0 || n == 1) {
            return 1;                             // base case
        } else {
            return n * findFactorial(n - 1);      // recursive case
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        sc.close();

        int result = findFactorial(n);            // call the method
        System.out.println("Factorial of " + n + " is " + result);   // print it
    }
}