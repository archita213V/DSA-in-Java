import java.util.*;
public class search_in_sorted_matrix {
    public static boolean search_element(int arr[][],int key){
        int row=0;
        int col=arr.length-1;
        while(row<arr.length && col>=0){
            if(arr[row][col]==key){
                System.out.println("Element found at index:"+"("+row+","+col+")");
                return true;
            }
            else if(key<arr[row][col]){
                col--;
            }
            else{
                row++;
            }
        } 
        System.out.println("key not found:");
        return false;  
    }
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        int key=32;
        int arr [][]=new int [4][4];
        System.out.println("enter element:");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        search_element(arr,key);

    }
    
}
