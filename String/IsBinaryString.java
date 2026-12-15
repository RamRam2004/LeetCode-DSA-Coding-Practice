public class IsBinaryString {
    public static void main(String[] args) {
        String text = "101101";
        boolean binary = true;
        for (char ch : text.toCharArray()) {
            if (ch != '0' && ch != '1') {
                binary = false;
                break;
            }
        }
        System.out.println("\"" + text + "\" is binary: " + binary);
    }
}
