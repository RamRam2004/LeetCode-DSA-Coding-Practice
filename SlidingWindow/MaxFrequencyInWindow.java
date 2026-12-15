public class MaxFrequencyInWindow {
    public static void main(String[] args) {
        String s = "aabbbcc";
        int k = 4;
        int overall = 0;
        for (int i = 0; i <= s.length() - k; i++) {
            int[] freq = new int[26];
            for (int j = i; j < i + k; j++) {
                freq[s.charAt(j) - 'a']++;
            }
            for (int f : freq) {
                overall = Math.max(overall, f);
            }
        }
        System.out.println("Maximum character frequency in any window of size " + k + ": " + overall);
    }
}
