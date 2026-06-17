public class instance_of {
    public static void main(String[] args) {
        String str = "Hello";
        Integer num = 10;

        // Check if str is an instance of String
        System.out.println("str instanceof String: " + (str instanceof String));  // true

        // Check if num is an instance of Number
        System.out.println("num instanceof Number: " + (num instanceof Number));  // true

        // Check if str is an instance of Object (superclass of all classes)
        System.out.println("str instanceof Object: " + (str instanceof Object));  // true

    }
}
