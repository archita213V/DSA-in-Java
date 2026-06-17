//INbuilt function.
package ArrayList;
import java.util.ArrayList;
import java.util.Collections;
public class sorting_an_arraylist {
    public static void main(String args[]){
        ArrayList<Integer>list=new ArrayList<>();
        list.add(5);
        list.add(9);
        list.add(7);
        list.add(2);
        list.add(6);
        list.add(3);
        //in ascending order
        Collections.sort(list);
        System.out.println(list);
        //in descending order
        Collections.sort(list,Collections.reverseOrder());
        System.out.println(list);
    }
}
