import java.util.*;
public class swap {
    public static void find_swap(int a,int b){
        //swap
        int temp=a;
        a=b;
        b=temp; 
        System.out.println("after swaping a will be: " +a);
        System.out.println("after swaping b will be: " +b);

    }
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        find_swap(a,b);
        
    }
    
}
