public class IsSubsequenceTwoPointers {
    public static void main(String[] args) {
        String sub = "abc", text = "ahbgdc";
        int i = 0, j = 0;
        while (i < sub.length() && j < text.length()) {
            if (sub.charAt(i) == text.charAt(j)) i++;
            j++;
        }
        System.out.println("\"" + sub + "\" is a subsequence of \"" + text + "\": " + (i == sub.length()));
    }
}
