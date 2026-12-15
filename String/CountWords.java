public class CountWords {
    public static void main(String[] args) {
        String text = "  Java makes  programming fun  ";
        String trimmed = text.trim();
        int count = trimmed.isEmpty() ? 0 : trimmed.split("\\s+").length;
        System.out.println("Word count: " + count);
    }
}
