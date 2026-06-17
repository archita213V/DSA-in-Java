import java.util.*;
/*public class fun_with_parameters {
    public static void printsum(int num1,int num2){
    int sum= num1+num2;
    System.out.println("Sum : " +sum);
    }
    public static void main (String args[]){
    Scanner sc = new Scanner (System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    printsum(a,b);

    
    }
}*/

public class fun_with_parameters {
    public static int printsum(int num1,int num2){
    int sum= num1+num2;
    return sum;
    }
    public static void main (String args[]){
    Scanner sc = new Scanner (System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    int sum = printsum(a,b);
    System.out.println("Sum : " +sum);

    
    }
}
