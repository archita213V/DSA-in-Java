import java.util.*;
public class pairs_in_array {
    public static void print_pairs(int arr[]){
        int tp=0;
        for(int i=0;i<arr.length;i++){
            int current=arr[i];
            for(int j=i+1;j<arr.length;j++){
                System.out.print("("+current +"," +arr[j] +")");
                tp++;
            }
            System.out.println();
        }
         System.out.println("Total pairs:"+tp);
    }
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        int arr[]=new int[5];
        System.out.println("Enter elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        print_pairs(arr);
    }
    
}
