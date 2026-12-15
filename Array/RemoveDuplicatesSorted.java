import java.util.Arrays;

public class RemoveDuplicatesSorted {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4, 5};
        if (arr.length == 0) {
            System.out.println("Length: 0");
            return;
        }
        int k = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[k - 1]) {
                arr[k++] = arr[i];
            }
        }
        System.out.println("Length after removing duplicates: " + k);
        System.out.println("Unique elements: " + Arrays.toString(Arrays.copyOf(arr, k)));
    }
}
