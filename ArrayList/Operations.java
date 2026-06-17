package ArrayList;
import java.util.ArrayList;
public class Operations {
    public static void main(String args []){
        ArrayList<Integer> list = new ArrayList<>();
        //add operation  TC=O(1)
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);
        //or O(n)
        //list.add(2,9);
        //System.out.println(list);
        //get operation
        int element=list.get(2);
        System.out.println(element);
        //remove operation
        list.remove(4);
        System.out.println(list);
        //set operation\
        list.set(2,10);
        System.out.println(list);
        //conatins operation
        System.out.println(list.contains(1));
        System.out.println(list.contains(15));

    }
    
}
