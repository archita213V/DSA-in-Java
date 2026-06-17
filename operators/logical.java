public class logical {
    public static void main(String[] args) {
        int a = 10, b = 20;
        boolean x=((a < b) && (b > 15));
        boolean y=((a > b) || (b > 15));
        boolean z=!(a == b);
        System.out.println("(a < b) && (b > 15): " +x ); // true
        System.out.println("(a > b) || (b > 15): " +y ); // true
        System.out.println("!(a == b): " +z ); // true
    }
    
}
