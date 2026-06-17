import java.util.*;
public class insertionsort {
    public static void insertion_sort(int arr[]){
        for (int i=1;i<arr.length;i++){
            int curr=i;
            int prev=i-1;
            //find the position of insertion
            while(prev>=0 && arr[prev]>curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            //insertion
            arr[prev+1]=curr;
        }
        System.out.print("sorted array is:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        
    }
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        int arr[]=new int[5];
        System.out.println("Enter element");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        insertion_sort(arr);
    }
    
}
