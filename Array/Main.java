import java.util.Arrays;

public class Main {
    static int[] minMax(int[] a) {
        int min = a[0], max = a[0];
        for (int x : a) { min = Math.min(min, x); max = Math.max(max, x); }
        return new int[]{min, max};
    }

    static void reverse(int[] a) {
        int left = 0, right = a.length - 1;
        while (left < right) {
            int t = a[left]; a[left++] = a[right]; a[right--] = t;
        }
    }

    static Integer secondLargest(int[] a) {
        Integer first = null, second = null;
        for (int x : a) {
            if (first == null || x > first) { second = first; first = x; }
            else if (x != first && (second == null || x > second)) second = x;
        }
        return second;
    }

    public static void main(String[] args) {
        int[] a = {8, 3, 12, 5, 12, 1};
        System.out.println("Min and max: " + Arrays.toString(minMax(a)));
        System.out.println("Second largest: " + secondLargest(a));
        reverse(a);
        System.out.println("Reversed: " + Arrays.toString(a));
    }
}
