import java.util.*;
public class squarePattern {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.print("enter the number of row:");
        int rows=sc.nextInt();

        for(int i=0;i<rows;i++){
            for(int j=0;j<rows;j++){
                System.out.print("*");

            }
            System.out.println("/n/n/n");

        }
        sc.close();

        
    }
}
