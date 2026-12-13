import java.util.*;
public class avergeSum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[100];
        System.out.println("enter the size of arrray:");
        int size=sc.nextInt();
        System.out.print("insert the array number:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<size;i++){
            sum=sum+arr[i];

        }
        double averge=(double)sum/size;
        System.out.println("sum of array:"+sum);
        System.out.print("averge of array:"+averge);
        sc.close();
        
        
    }
}