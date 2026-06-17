import java.util.*;
public class largest_num {
    public static void find_largest(int arr[]){
        int large=Integer.MIN_VALUE;
        int small=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(large<arr[i]){
                large=arr[i];
            }
        if(small>arr[i]){
            small=arr[i];
        }
    }
        System.out.println("largest element is:"+large);
        System.out.println("Smallest element is:"+small);
        
        
    }
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        int arr[]=new int[5];
        System.out.println("Enter elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        find_largest(arr);
        
        
    }
}
    