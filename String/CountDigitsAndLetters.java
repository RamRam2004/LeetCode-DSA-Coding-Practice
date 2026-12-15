public class CountDigitsAndLetters {
    public static void main(String[] args) {
        String text = "Java8 has 2 versions";
        int letters = 0, digits = 0;
        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) letters++;
            else if (Character.isDigit(ch)) digits++;
        }
        System.out.println("Letters: " + letters + ", Digits: " + digits);
    }
}
