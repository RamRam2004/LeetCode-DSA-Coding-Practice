import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        Set<Integer> seen = new HashSet<>();
        boolean hasDuplicate = false;
        for (int num : nums) {
            if (!seen.add(num)) {
                hasDuplicate = true;
                break;
            }
        }
        System.out.println("Contains duplicate: " + hasDuplicate);
    }
}
