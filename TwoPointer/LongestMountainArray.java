public class LongestMountainArray {
    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 7, 3, 2, 5};
        int best = 0;
        for (int peak = 1; peak < arr.length - 1; peak++) {
            if (arr[peak] > arr[peak - 1] && arr[peak] > arr[peak + 1]) {
                int left = peak, right = peak;
                while (left > 0 && arr[left - 1] < arr[left]) left--;
                while (right < arr.length - 1 && arr[right + 1] < arr[right]) right++;
                best = Math.max(best, right - left + 1);
            }
        }
        System.out.println("Longest mountain length: " + best);
    }
}
