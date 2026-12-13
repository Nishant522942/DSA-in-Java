import java.util.Arrays;

public class Main {
    // Kadane's algorithm: O(n) time, O(1) extra space.
    static int maxSubarraySum(int[] a) {
        int best = a[0], current = a[0];
        for (int i = 1; i < a.length; i++) {
            current = Math.max(a[i], current + a[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    // Maximum profit from one buy followed by one sell.
    static int maxStockProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, best = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            best = Math.max(best, price - minPrice);
        }
        return best;
    }

    static void rotateRight(int[] a, int k) {
        if (a.length == 0) return;
        k %= a.length;
        reverse(a, 0, a.length - 1);
        reverse(a, 0, k - 1);
        reverse(a, k, a.length - 1);
    }

    static void reverse(int[] a, int left, int right) {
        while (left < right) {
            int temp = a[left]; a[left++] = a[right]; a[right--] = temp;
        }
    }

    public static void main(String[] args) {
        int[] values = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Maximum subarray sum: " + maxSubarraySum(values));
        System.out.println("Maximum stock profit: " + maxStockProfit(new int[]{7, 1, 5, 3, 6, 4}));
        int[] a = {1, 2, 3, 4, 5};
        rotateRight(a, 2);
        System.out.println("Rotated array: " + Arrays.toString(a));
    }
}
