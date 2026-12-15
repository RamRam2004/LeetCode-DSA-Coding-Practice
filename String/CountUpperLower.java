public class CountUpperLower {
    public static void main(String[] args) {
        String text = "Java Programming Language";
        int upper = 0, lower = 0;
        for (char ch : text.toCharArray()) {
            if (Character.isUpperCase(ch)) upper++;
            else if (Character.isLowerCase(ch)) lower++;
        }
        System.out.println("Uppercase: " + upper + ", Lowercase: " + lower);
    }
}
