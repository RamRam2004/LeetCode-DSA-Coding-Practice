public class CountSubstringsWithAllThreeChars {
    public static void main(String[] args) {
        String s = "abcabc";
        int[] last = {-1, -1, -1};
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
            if (last[0] >= 0 && last[1] >= 0 && last[2] >= 0) {
                count += 1 + Math.min(last[0], Math.min(last[1], last[2]));
            }
        }
        System.out.println("Substrings containing a, b and c: " + count);
    }
}
