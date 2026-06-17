import java.util.*;
public class largest_string{
    public static void printlarge(String[] str){
        String largest =str[0];
        for(int i=1;i<str.length;i++){
            if(largest.compareTo(str[i])<0){
                largest=str[i];
            }
        }
        System.out.println("largest string is:"+largest);
    }
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of string:");
        int n=sc.nextInt();
        System.out.println("enter string:");
        String str[]=new String[n];
        for(int i=0;i<n;i++){
            str[i]=sc.next();
        }
        printlarge(str);

    }
}