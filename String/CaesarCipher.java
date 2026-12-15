public class CaesarCipher {
    public static void main(String[] args) {
        String text = "Hello, World!";
        int shift = 3;
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                result.append((char) ('A' + (ch - 'A' + shift) % 26));
            } else if (Character.isLowerCase(ch)) {
                result.append((char) ('a' + (ch - 'a' + shift) % 26));
            } else {
                result.append(ch);
            }
        }
        System.out.println("Encrypted: " + result);
    }
}
