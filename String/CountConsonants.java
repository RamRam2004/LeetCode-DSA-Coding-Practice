public class CountConsonants {
    public static void main(String[] args) {
        String text = "Programming is fun";
        int count = 0;
        for (char ch : text.toLowerCase().toCharArray()) {
            if (ch >= 'a' && ch <= 'z' && "aeiou".indexOf(ch) == -1) count++;
        }
        System.out.println("Consonant count: " + count);
    }
}
