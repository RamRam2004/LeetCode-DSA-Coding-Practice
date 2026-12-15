import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateChars {
    public static void main(String[] args) {
        String text = "programming";
        Set<Character> seen = new LinkedHashSet<>();
        for (char ch : text.toCharArray()) seen.add(ch);
        StringBuilder result = new StringBuilder();
        for (char ch : seen) result.append(ch);
        System.out.println("Without duplicates: " + result);
    }
}
