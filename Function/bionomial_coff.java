import java.util.*;
public class bionomial_coff {
    public static int find_fact(int a){
        int f=1;
        for(int i=1;i<=a;i++){
            f=f*i;
        }
        return f;
    }
    public static int bincoff(int n,int r){
        int fact_n = find_fact(n);
        int fact_r = find_fact(r);
        int fact_nmr = find_fact(n-r);
        int bc = fact_n/(fact_r*fact_nmr);
        return bc;
         
    }
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        int bio=bincoff(x,y);
        System.out.println("bionomial cofficient is:" +bio);

       

    }

    
}
