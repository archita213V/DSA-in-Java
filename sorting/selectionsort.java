import java.util.*;
public class selectionsort {
public static void selection_sort(int arr[]){
    for(int i=0;i<arr.length-1;i++){
        int minpos=i;
        for(int j=i+1;j<arr.length;j++){
            if(arr[j]<arr[minpos]){
                minpos=j;
            }
        }
                //swap
                int temp=arr[minpos];
                arr[minpos]=arr[i];
                arr[i]=temp;
    }
    System.out.println("sorted array is:");
    for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]+" ");
    }
}
public static void main(String []args){
    Scanner sc=new Scanner (System.in);
    int arr[]=new int[6];
    System.out.println("Enter element:");
    for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
    }
    selection_sort(arr);
    
}
    
}
