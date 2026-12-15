import java.util.HashSet;
import java.util.Set;

public class ContainsNearbyDuplicate {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1, 2, 3};
        int k = 3;
        Set<Integer> window = new HashSet<>();
        boolean found = false;
        for (int i = 0; i < nums.length; i++) {
            if (i > k) window.remove(nums[i - k - 1]);
            if (!window.add(nums[i])) {
                found = true;
                break;
            }
        }
        System.out.println("Contains nearby duplicate within distance " + k + ": " + found);
    }
}
