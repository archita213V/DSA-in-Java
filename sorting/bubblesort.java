import java.util.*;
public class bubblesort {
    public static void bubble_sort(int arr[]){
        for(int i=0;i<arr.length-1;i++){       // control passes
            for(int j=0;j<arr.length-i-1;j++){     // compare and swap adjacent element
                if(arr[j]>arr[j+1]){
                    //swap
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("sorted array is:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
        System.out.println("Enter element:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        bubble_sort(arr);
    }
    
}
