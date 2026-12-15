public class IsSubsequence {
    public static void main(String[] args) {
        String sub = "ace";
        String text = "abcde";
        int i = 0;
        for (int j = 0; j < text.length() && i < sub.length(); j++) {
            if (sub.charAt(i) == text.charAt(j)) i++;
        }
        System.out.println("\"" + sub + "\" is a subsequence of \"" + text + "\": " + (i == sub.length()));
    }
}
