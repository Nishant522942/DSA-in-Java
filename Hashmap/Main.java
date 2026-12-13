import java.util.HashMap;
import java.util.Map;

public class Main {
    static Map<Integer, Integer> frequencies(int[] a) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int x : a) map.put(x, map.getOrDefault(x, 0) + 1);
        return map;
    }

    static Character firstNonRepeating(String s) {
        Map<Character, Integer> count = new HashMap<>();
        for (char c : s.toCharArray()) count.put(c, count.getOrDefault(c, 0) + 1);
        for (char c : s.toCharArray()) if (count.get(c) == 1) return c;
        return null;
    }

    static boolean areAnagrams(String a, String b) {
        if (a.length() != b.length()) return false;
        Map<Character, Integer> count = new HashMap<>();
        for (char c : a.toCharArray()) count.put(c, count.getOrDefault(c, 0) + 1);
        for (char c : b.toCharArray()) {
            int n = count.getOrDefault(c, 0);
            if (n == 0) return false;
            count.put(c, n - 1);
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(frequencies(new int[]{1, 2, 1, 3, 2, 1}));
        System.out.println("First unique character: " + firstNonRepeating("swiss"));
        System.out.println("listen / silent are anagrams: " + areAnagrams("listen", "silent"));
    }
}
