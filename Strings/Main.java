public class Main {
    static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }
    static boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return cleaned.equals(reverse(cleaned));
    }
    static int[] countVowelsConsonants(String s) {
        int vowels = 0, consonants = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                if ("aeiou".indexOf(c) >= 0) vowels++;
                else consonants++;
            }
        }
        return new int[]{vowels, consonants};
    }
    public static void main(String[] args) {
        String text = "Madam";
        System.out.println("Reverse: " + reverse(text));
        System.out.println("Is palindrome: " + isPalindrome(text));
        int[] counts = countVowelsConsonants("Data Structures");
        System.out.println("Vowels: " + counts[0] + ", consonants: " + counts[1]);
    }
}
