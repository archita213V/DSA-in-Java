public class check_prime {
    public static void isprime(int n) {
        if (n <= 1) {
            System.out.println("Not Prime");
            return;
        }
        for (int i = 2; i <= n - 1; i++) {
            if (n % i == 0) {
                System.out.println("Not Prime");
                return;  // stop here
            }
        }
        // if loop finishes, then number is prime
        System.out.println("Prime");
    }

    public static void main(String[] args) {
        isprime(5);
    }
}
