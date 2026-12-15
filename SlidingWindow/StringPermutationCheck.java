import java.util.Arrays;

public class StringPermutationCheck {
    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";
        int n = s1.length();
        int[] c1 = new int[26], c2 = new int[26];
        for (int i = 0; i < n; i++) {
            c1[s1.charAt(i) - 'a']++;
            c2[s2.charAt(i) - 'a']++;
        }
        boolean found = Arrays.equals(c1, c2);
        for (int i = n; i < s2.length() && !found; i++) {
            c2[s2.charAt(i) - 'a']++;
            c2[s2.charAt(i - n) - 'a']--;
            found = Arrays.equals(c1, c2);
        }
        System.out.println("s2 contains a permutation of s1: " + found);
    }
}
