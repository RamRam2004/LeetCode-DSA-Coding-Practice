public class ReverseEachWord {
    public static void main(String[] args) {
        String sentence = "Java is fun";
        StringBuilder result = new StringBuilder();
        for (String word : sentence.split(" ")) {
            result.append(new StringBuilder(word).reverse()).append(" ");
        }
        System.out.println("Each word reversed: " + result.toString().trim());
    }
}
