import java.util.Scanner;

public class reverse_array {
    public static void reverse(int arr[]){
        int first=0,last=arr.length-1;
        while(first<last){
            int temp=arr[first];
            arr[first]=arr[last];
            arr[last]=temp;
            first++;
            last--;
        }
        System.out.println("reversed array is:");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
        
    }
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        int arr[]=new int[5];
        System.out.println("Enter elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        reverse(arr);
        
    }
    
}
