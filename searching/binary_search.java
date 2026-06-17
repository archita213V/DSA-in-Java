import java.util.*;
public class binary_search {
    public static int find_key(int arr[],int key){
        int low=0,high=arr.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==key){     //found
                return mid;
            }
            if(arr[mid]<key){     //right
                low=mid+1;
            }
            else{
                high=mid-1;      //left
            }
        }
        return -1;
        }
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter key:");
            int key=sc.nextInt();
            int arr[]=new int[6];
            System.out.println("Enter elements:");
            for(int i=0;i<arr.length;i++){
                arr[i]=sc.nextInt();
            }
            int index= find_key(arr,key);
            System.out.println("key is at index:"+index);
        }
    }
    

