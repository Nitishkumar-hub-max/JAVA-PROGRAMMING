import java.util.*;

public class power {
    public static int findPower(int base,int exponent){
        if(exponent==0){
            return 1;
    }
    else{
        return base* findPower(base,exponent-1);
    }

    

    }

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Base: ");
        int base = sc.nextInt();
        System.out.print("Enter the exponent:");
        int exponent =sc.nextInt();
        System.out.print("powe of the number:"+findPower(base,exponent));
        sc.close();

        
    }
}