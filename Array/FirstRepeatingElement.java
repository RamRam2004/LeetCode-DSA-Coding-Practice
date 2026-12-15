import java.util.HashSet;
import java.util.Set;

public class FirstRepeatingElement {
    public static void main(String[] args) {
        int[] nums = {10, 5, 3, 4, 3, 5, 6};
        Set<Integer> seen = new HashSet<>();
        Integer repeated = null;
        for (int num : nums) {
            if (!seen.add(num)) {
                repeated = num;
                break;
            }
        }
        System.out.println(repeated == null ? "No repeating element" : "First repeating element: " + repeated);
    }
}
