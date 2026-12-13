public class Main {
    static boolean isOdd(int n) { return (n & 1) == 1; }
    static boolean isKthBitSet(int n, int k) { return (n & (1 << k)) != 0; }

    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) { n &= (n - 1); count++; }
        return count;
    }

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        int n = 12;
        System.out.println("Is odd: " + isOdd(n));
        System.out.println("Bit 2 is set: " + isKthBitSet(n, 2));
        System.out.println("Set bits: " + countSetBits(n));
        System.out.println("16 is power of two: " + isPowerOfTwo(16));
    }
}
