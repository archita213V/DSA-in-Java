public class stringconversion {

    public static void main(String []args){
        //string->int
        System.out.println(Integer.parseInt("123"));
       //int->string
       //1 String.valueOf()
       int num = 1234;
        String str = String.valueOf(num);
        System.out.println("Integer value: " + num);
        System.out.println("String value: " + str);
        //2 Integer.toString()
        int a = 5678;
        String s = Integer.toString(a);
        System.out.println("Integer: " + a);
        System.out.println("String: " + s);
    }
        //char->string
        char[] arr = {'D','O','G'};
        String s1 = new String(arr);
        
       
        //string->char
         String str = "Hello";
        char ch = str.charAt(0);  // Get first character
        

    }    