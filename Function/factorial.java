import java.util.*;
public class factorial {
    public static int find_factorial(int n){
        int f=1;
        for(int i=1;i<=n;i++){
             f=f*i;
        }
        return f;
    }
    public static void main(String []agrs){
        Scanner sc = new Scanner (System.in);
        int a=sc.nextInt();
        int factorial=find_factorial(a);
        System.out.println("Factorial will be: " +factorial);


    }
    
}
