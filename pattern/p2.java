import java.util.*;
public class p2 {
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter no of rows:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=i;j<=n-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
