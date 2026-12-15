public class SumOfDigitsInString {
    public static void main(String[] args) {
        String text = "a1b2c3d4";
        int sum = 0;
        for (char ch : text.toCharArray()) {
            if (Character.isDigit(ch)) sum += ch - '0';
        }
        System.out.println("Sum of digits: " + sum);
    }
}
