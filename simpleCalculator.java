import java.util.*;
public  class simpleCalculator{
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the first number:");
        int a=sc.nextInt();
        System.out.print("enter the second number:");
        int b=sc.nextInt();

        System.out.println("choose the operation you want to perform:");
        System.out.println("+.Addition");
        System.out.println("-.Substraction");
        System.out.println("*.Multiplication"); 
        System.out.println("/.Division");
        System.out.println("%.Modulus");
        System.out.println("Enter the operator:");
        char opertions=sc.next().charAt(0);

        switch(opertions){
            case '+':
                System.out.println("sum="+(a+b));
                break;
            case '-':
                System.out.println("substraction="+(a-b));
                break;

            case '*':
                System.out.println("multiplication="+(a*b));
                break;
            case '/':
                System.out.println("division="+(a/b));
                break;
            case '%':
                System.out.println("modulus="+(a%b));
                break;   
            default:
                System.out.println("invalid input");
                sc.close();

        }
    }
    
}
