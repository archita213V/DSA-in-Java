import java.util.*;
public class sub_string {
    public static String substring(String str,int si,int ei){
        String substr="";
        for(int i=si;i<ei;i++){
            substr+=str.charAt(i);
        }
        return substr;
    }
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter string ,si and ei:");
        String str=sc.next();
        int si=sc.nextInt();
        int ei=sc.nextInt();
        System.out.println(substring(str,si,ei));
        // inbuilt function.
        System.out.println(str.substring(0,7));
    }
    
}
