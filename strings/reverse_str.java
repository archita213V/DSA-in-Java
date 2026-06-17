import java.util.*;
public class reverse_str {
    public static void main(String args []){
       Scanner sc=new Scanner (System.in);
       System.out.println("enter string:");
       String str=sc.next();
       String reverse=" ";
       //loop from the last character to the first character.
       for(int i=str.length()-1;i>=0;i--){
        reverse=reverse+str.charAt(i);
       }
       System.out.println("original string:"+str);
       System.out.println("reverse string:"+reverse);
    }    
}
