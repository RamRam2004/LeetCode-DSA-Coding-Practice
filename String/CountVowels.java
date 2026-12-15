public class CountVowels {
    public static void main(String[] args) {
        String text = "Programming is fun";
        int count = 0;
        for (char ch : text.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(ch) != -1) {
                count++;
            }
        }
        System.out.println("Vowel count: " + count);
    }
}
