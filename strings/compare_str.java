import java.util.*;
public class compare_str {
    public static void comparestring(String s1,String s2,String s3){
        if(s1==s2){
            System.out.println("Strings are equal");
        }
        else {
            System.out.println("Strings are not equal ");
        }
        if(s1==s3){
            System.out.println("Strings are equal");
        }
        else {
            System.out.println("Strings are not equal ");
        }
        if(s1.equals(s3)){
            System.out.println("srings are equal");
        }
        else{
            System.out.println("strings are not equal");
        }
        System.out.println(s1.compareTo(s2));
        System.out.println(s1.compareTo(s3));
        
    }
    public static void main(String []args){
        System.out.println("Enter string:");
        String s1="Archita";
        String s2="Ayush";
        String s3=new String("Archita");
        comparestring(s1,s2,s3);
    }
    
}
