import java.util.*;
public class invertedHaifPyramidWithNum {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int rows=sc.nextInt();

        for(int i=0;i<=rows;i++){
            for(int j=0;j<=rows-i;j++){
                System.out.print(j+1);
                
            }
            System.out.println("");
        }
        sc.close();
    }
}

    

