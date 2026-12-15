import java.util.Map;
import java.util.TreeMap;

public class CharacterFrequency {
    public static void main(String[] args) {
        String text = "banana";
        Map<Character, Integer> freq = new TreeMap<>();
        for (char ch : text.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
