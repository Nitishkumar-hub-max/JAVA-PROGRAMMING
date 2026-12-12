import java.util.*;

public class secondLargest {

    public static int secondLargest1(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];
            if (x > largest) {
                second = largest;      // old largest becomes second
                largest = x;           // x is the new largest
            } else if (x > second && x != largest) {
                second = x;
            }
        }
        return second;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        int result = secondLargest1(arr);
        if (result == Integer.MIN_VALUE) {
            System.out.println("No second largest element");
        } else {
            System.out.println("Second largest: " + result);
        }
    }
}