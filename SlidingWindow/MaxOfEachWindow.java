import java.util.Arrays;

public class MaxOfEachWindow {
    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int[] result = new int[arr.length - k + 1];
        for (int i = 0; i <= arr.length - k; i++) {
            int max = arr[i];
            for (int j = i + 1; j < i + k; j++) {
                max = Math.max(max, arr[j]);
            }
            result[i] = max;
        }
        System.out.println("Maximum of each window: " + Arrays.toString(result));
    }
}
