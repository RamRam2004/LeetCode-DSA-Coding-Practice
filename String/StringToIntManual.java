public class StringToIntManual {
    public static void main(String[] args) {
        String text = "-12345";
        int sign = 1, start = 0;
        if (text.charAt(0) == '-') {
            sign = -1;
            start = 1;
        }
        int result = 0;
        for (int i = start; i < text.length(); i++) {
            result = result * 10 + (text.charAt(i) - '0');
        }
        System.out.println("Converted integer: " + (sign * result));
    }
}
