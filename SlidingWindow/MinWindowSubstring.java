public class MinWindowSubstring {
    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        int[] need = new int[128], have = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        int required = t.length(), formed = 0;
        int left = 0, bestLen = Integer.MAX_VALUE, bestStart = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            have[c]++;
            if (need[c] > 0 && have[c] == need[c]) formed++;
            while (formed == required) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                char l = s.charAt(left);
                have[l]--;
                if (need[l] > 0 && have[l] < need[l]) formed--;
                left++;
            }
        }
        System.out.println("Minimum window: " + (bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen)));
    }
}
