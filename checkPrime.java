import java.util.*;

public class checkPrime {

    public static boolean isPrime(int n) {
        if (n <= 1) return false;          // 0, 1, negatives
        for (int i = 2; i * i <= n; i++) { // only go up to √n
            if (n % i == 0) {
                return false;              // found a divisor → not prime
            }
        }
        return true;                       // no divisor found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        sc.close();

        if (isPrime(num)) {
            System.out.println(num + " is a prime number");
        } else {
            System.out.println(num + " is not a prime number");
        }
    }
}