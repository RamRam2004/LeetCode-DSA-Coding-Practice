public class CapitalizeEachWord {
    public static void main(String[] args) {
        String text = "hello world from java";
        String[] words = text.split(" ");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
            }
            if (i < words.length - 1) {
                result.append(" ");
            }
        }
        System.out.println("Capitalized: " + result);
    }
}
