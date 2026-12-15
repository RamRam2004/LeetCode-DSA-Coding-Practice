public class RemoveVowels {
    public static void main(String[] args) {
        String text = "Programming is fun";
        String result = text.replaceAll("(?i)[aeiou]", "");
        System.out.println("Without vowels: " + result);
    }
}
