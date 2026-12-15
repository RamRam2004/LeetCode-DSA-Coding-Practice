public class IsNumeric {
    public static void main(String[] args) {
        String text = "12345";
        boolean numeric = !text.isEmpty();
        for (char ch : text.toCharArray()) {
            if (!Character.isDigit(ch)) {
                numeric = false;
                break;
            }
        }
        System.out.println("\"" + text + "\" is numeric: " + numeric);
    }
}
