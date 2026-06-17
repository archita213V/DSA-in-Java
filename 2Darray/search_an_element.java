import java.util.*;
public class search_an_element {
    public static boolean search_element(int arr[][]){
        int key=34;
        for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
            if(arr[i][j]==key){
                System.out.println("element fount at indices:"+"("+i+","+j+")");
                return true;
            }
        }
    }
    System.out.println("Element not found");
    return false;
}

   public static void main (String args[]){
    Scanner sc=new Scanner (System.in);
    int arr[][]=new int[3][3];
    int n=arr.length;
    int m=arr[0].length;
    System.out.println("Enter element:");
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            arr[i][j]=sc.nextInt();
        }
    }
    System.out.println("print array:");
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
   }
   search_element(arr);
}

}
