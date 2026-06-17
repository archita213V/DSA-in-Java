import java.util.Arrays;
public class inbuilt_sort {
    public static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
    }
    public static void main(String[]args){
        int arr[]={5,4,1,3,2};
        Arrays.sort(arr);  
        printArray(arr);
        // for range.
        Arrays.sort(arr,0,3);
        printArray(arr);   //for index 2
    
    }
    
}
