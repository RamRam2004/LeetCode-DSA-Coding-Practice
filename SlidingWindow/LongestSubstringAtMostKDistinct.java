import java.util.HashMap;
import java.util.Map;

public class LongestSubstringAtMostKDistinct {
    public static void main(String[] args) {
        String s = "eceba";
        int k = 2;
        Map<Character, Integer> counts = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            counts.merge(s.charAt(right), 1, Integer::sum);
            while (counts.size() > k) {
                char l = s.charAt(left++);
                counts.merge(l, -1, Integer::sum);
                if (counts.get(l) == 0) counts.remove(l);
            }
            best = Math.max(best, right - left + 1);
        }
        System.out.println("Longest substring with at most " + k + " distinct characters: " + best);
    }
}
