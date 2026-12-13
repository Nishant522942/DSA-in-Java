public class Main {
    static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    static int fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    static int sumDigits(int n) {
        n = Math.abs(n);
        if (n < 10) return n;
        return n % 10 + sumDigits(n / 10);
    }
    public static void main(String[] args) {
        System.out.println("5!: " + factorial(5));
        System.out.println("Fibonacci(7): " + fibonacci(7));
        System.out.println("Digit sum of 1234: " + sumDigits(1234));
    }
}
