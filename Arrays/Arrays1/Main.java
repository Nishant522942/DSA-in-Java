import java.util.Arrays;

public class Main {
    static int linearSearch(int[] a, int target) {
        for (int i = 0; i < a.length; i++) if (a[i] == target) return i;
        return -1;
    }

    static int sum(int[] a) {
        int total = 0;
        for (int x : a) total += x;
        return total;
    }

    static void moveZeroesToEnd(int[] a) {
        int write = 0;
        for (int x : a) if (x != 0) a[write++] = x;
        while (write < a.length) a[write++] = 0;
    }

    public static void main(String[] args) {
        int[] a = {0, 4, 0, 2, 7, 0, 1};
        System.out.println("Index of 7: " + linearSearch(a, 7));
        System.out.println("Sum: " + sum(a));
        moveZeroesToEnd(a);
        System.out.println("After moving zeroes: " + Arrays.toString(a));
    }
}
