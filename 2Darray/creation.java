import java.util.*;
public class creation {
    public static void main (String args[]){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter size of 2d array:");
        int n=sc.nextInt();
        int m=sc.nextInt();
        int arr[][]=new int[n][m];
        System.out.println("Enter elements:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("print 2D array:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        

    }
    
}
