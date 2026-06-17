public class call_function {
    // call by value 
    public static void change_value(int x){
        x=10;
         System.out.println(x);// output: 10
    }
    public static void main(String[] args){
        int a=5;
        change_value(a);
         System.out.println(a);// output: 5 value will not change.
       
    }
    
}
