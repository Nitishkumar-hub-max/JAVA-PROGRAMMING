import java.util.Scanner;

public class reverseArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[100];
        System.out.println("enter the size of array:");
        int size=sc.nextInt();
        System.out.println("inserted the array element:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Reversed array:");
        for(int i=size-1;i>=0;i--){
            System.out.print(+arr[i]+" ");
        }
        sc.close();

        
    }
    
}
