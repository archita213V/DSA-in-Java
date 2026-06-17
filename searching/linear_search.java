import java.util.*;
public class linear_search {
    public static int search(int num[],int key){
        for(int i=0;i<num.length;i++){
            if(num[i]==key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        int num[]=new int[5];
        System.out.println("Enter elements:");
        for(int i=0;i<num.length;i++){
            num[i]=sc.nextInt();
        }
        System.out.println("Enter key element");
        int key=sc.nextInt();
        int index=search(num,key);
        if(index==-1){
        System.out.println("Not found");
        }
        else{
            System.out.println("key is at index:"+index);
        }
    }

    
}
