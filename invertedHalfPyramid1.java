import java.util.*;

public class invertedHalfPyramid1 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int row = sc.nextInt();

        for (int i = 0; i < row; i++) {
            // Print spaces
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            // Print stars
            for (int j = 0; j < row-i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        sc.close();
    }
}