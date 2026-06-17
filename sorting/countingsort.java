import java.util.*;
public class countingsort {
    public static int maximum(int arr[]){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){    
            if(max<arr[i]){                      // Math.max(max,arr[i]);
                max=arr[i];
            }
        }
        return max;
    }
    public static void countsort(int arr[]){
        int i;
        //find max element
        int max=maximum(arr);
        //create the count array
        int count[]=new int[max+1];
        //initialize the count array to 0
        for (i=0;i<count.length;i++){           // OR Arrays.fill(count,0)
            count[i]=0;
        }
        //increment counts
        for (i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        //sorting array
        int j=0;
        for(i=0;i<count.length;i++){
            while(count[i]>0){
            arr[j]=i;
            j++;
            count[i]--;
            }
        }                                              //        for print array-
        System.out.println("sorted array is :");    // OR      System.out.println("Sorted array:");
        for(i=0;i<arr.length;i++){                    //         for (int num : arr) {
            System.out.print(arr[i]+" ");             //         System.out.print(num + " ");
        }
    }
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        int arr[]=new int[5];
        System.out.println("Enter element:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        countsort(arr);

    }

    }

