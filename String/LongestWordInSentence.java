public class LongestWordInSentence {
    public static void main(String[] args) {
        String sentence = "Java programming language is powerful";
        String longest = "";
        for (String word : sentence.split("\\s+")) {
            if (word.length() > longest.length()) longest = word;
        }
        System.out.println("Longest word: " + longest);
    }
}
