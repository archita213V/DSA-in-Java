import java.util.*;
public class concatenation {
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter name:");
        String fname=sc.nextLine();
        String lname=sc.nextLine();
        String fullname=fname+" "+lname;
        System.out.println(fullname);
    }
}
