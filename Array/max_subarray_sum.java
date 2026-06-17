import java.util.*;
public class max_subarray_sum{
public static void max_sum(int arr[]){
    int cursum=0;
    int maxsum=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        int start=i;
        for(int j=i;j<arr.length;j++){
            int end=j;
            cursum=0;
            for(int k=start;k<=end;k++){
                cursum+=arr[k];
                if(cursum>maxsum){
                    maxsum=cursum;
                }
            }
        }
    }
    System.out.println("Maximus subarray sum is:"+maxsum);
}
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
        System.out.println("Enter element:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        max_sum(arr);
    }
}