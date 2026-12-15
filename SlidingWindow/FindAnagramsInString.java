import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAnagramsInString {
    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        int m = p.length();
        int[] pCount = new int[26], wCount = new int[26];
        for (char c : p.toCharArray()) pCount[c - 'a']++;
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            wCount[s.charAt(i) - 'a']++;
            if (i >= m) wCount[s.charAt(i - m) - 'a']--;
            if (i >= m - 1 && Arrays.equals(pCount, wCount)) result.add(i - m + 1);
        }
        System.out.println("Anagram start indices: " + result);
    }
}
