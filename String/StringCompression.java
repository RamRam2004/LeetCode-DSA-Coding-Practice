public class StringCompression {
    public static void main(String[] args) {
        String text = "aaabbcccc";
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            char current = text.charAt(i);
            int count = 0;
            while (i < text.length() && text.charAt(i) == current) {
                count++;
                i++;
            }
            result.append(current).append(count);
        }
        System.out.println("Compressed: " + result);
    }
}
