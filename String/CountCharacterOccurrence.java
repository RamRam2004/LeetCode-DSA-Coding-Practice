public class CountCharacterOccurrence {
    public static void main(String[] args) {
        String text = "mississippi";
        char target = 's';
        int count = 0;
        for (char ch : text.toCharArray()) {
            if (ch == target) {
                count++;
            }
        }
        System.out.println("'" + target + "' appears " + count + " times");
    }
}
