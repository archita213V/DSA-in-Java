import java.util.*;
public class Diagonalsum {
    //bruteforce approach.
public static int print_sum(int arr[][]){         //TC=O(n^2)
    int sum=0;
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
            if(i==j){
                sum+=arr[i][j];
            }
            else if(i+j==arr.length-1){
                sum+=arr[i][j];
            }
        }
    }
    return sum;
    //second approach
    /*for(int i=0;i<arr.length;i++){             //TC=O(n)
        //PD
        sum+=arr[i][i];
        //SD
        if(i!=arr.length-1-i){
            sum+=arr[i][arr.length-1-i];
        }
    }
    return sum;*/
}
public static void main(String []args){
    Scanner sc=new Scanner (System.in);
    int arr[][]=new int [4][4];
    System.out.println("enter element:");
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
            arr[i][j]=sc.nextInt();
        }
    }
    int sum= print_sum(arr);
    System.out.println("sum is:"+sum);

}
    
}
