import java.util.Arrays;

public class Main {
    static boolean[] sieve(int n) {
        boolean[] prime = new boolean[n + 1];
        Arrays.fill(prime, true);
        if (n >= 0) prime[0] = false;
        if (n >= 1) prime[1] = false;
        for (int p = 2; p <= n / p; p++)
            if (prime[p])
                for (int multiple = p * p; multiple <= n; multiple += p) prime[multiple] = false;
        return prime;
    }
    static int countDigits(long n) {
        n = Math.abs(n);
        if (n == 0) return 1;
        int count = 0;
        while (n > 0) { count++; n /= 10; }
        return count;
    }
    static long reverseDigits(long n) {
        long sign = n < 0 ? -1 : 1, value = Math.abs(n), result = 0;
        while (value > 0) { result = result * 10 + value % 10; value /= 10; }
        return sign * result;
    }
    public static void main(String[] args) {
        boolean[] primes = sieve(20);
        System.out.print("Primes up to 20: ");
        for (int i = 2; i < primes.length; i++) if (primes[i]) System.out.print(i + " ");
        System.out.println("\\nDigits in 12345: " + countDigits(12345));
        System.out.println("Reverse of 12340: " + reverseDigits(12340));
    }
}
