public class Main {
    static int binarySearch(int[] a, int target) {
        int low = 0, high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] == target) return mid;
            if (a[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    static int firstOccurrence(int[] a, int target) {
        int low = 0, high = a.length - 1, answer = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] >= target) {
                if (a[mid] == target) answer = mid;
                high = mid - 1;
            } else low = mid + 1;
        }
        return answer;
    }

    static int integerSqrt(int n) {
        if (n < 2) return n;
        int low = 1, high = n / 2, answer = 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (mid <= n / mid) { answer = mid; low = mid + 1; }
            else high = mid - 1;
        }
        return answer;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 2, 2, 5, 8, 9};
        System.out.println("Index of 8: " + binarySearch(a, 8));
        System.out.println("First index of 2: " + firstOccurrence(a, 2));
        System.out.println("Integer square root of 30: " + integerSqrt(30));
    }
}
