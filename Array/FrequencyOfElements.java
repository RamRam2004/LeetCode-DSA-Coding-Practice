import java.util.Map;
import java.util.TreeMap;

public class FrequencyOfElements {
    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3, 3, 3};
        Map<Integer, Integer> freq = new TreeMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey() + " appears " + entry.getValue() + " time(s)");
        }
    }
}
