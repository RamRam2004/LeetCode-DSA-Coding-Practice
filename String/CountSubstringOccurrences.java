public class CountSubstringOccurrences {
    public static void main(String[] args) {
        String text = "abababa";
        String pattern = "aba";
        int count = 0;
        for (int i = 0; i + pattern.length() <= text.length(); i++) {
            if (text.startsWith(pattern, i)) count++;
        }
        System.out.println("\"" + pattern + "\" occurs " + count + " times (overlapping)");
    }
}
