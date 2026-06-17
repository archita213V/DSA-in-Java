import java.util.*;
public class product_of_ab {
    public static int  find_product(int a,int b){
        int product=(a*b);
        return product;
        
         
    }
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int prod= find_product(a,b);
        System.out.println("the multiply will be: "+prod);
        
       

    }
    
    
}
