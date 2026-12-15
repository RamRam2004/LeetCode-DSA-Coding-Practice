import java.util.ArrayList;
import java.util.List;

public class SubsetsOfSet {
    static void subsets(int[] a, int idx, List<Integer> current) {
        if (idx == a.length) {
            System.out.println(current);
            return;
        }
        subsets(a, idx + 1, current);
        current.add(a[idx]);
        subsets(a, idx + 1, current);
        current.remove(current.size() - 1);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        subsets(nums, 0, new ArrayList<>());
    }
}
