public class ToggleCase {
    public static void main(String[] args) {
        String text = "Hello World";
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            result.append(Character.isUpperCase(ch) ? Character.toLowerCase(ch) : Character.toUpperCase(ch));
        }
        System.out.println("Toggled: " + result);
    }
}
