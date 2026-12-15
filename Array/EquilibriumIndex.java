public class EquilibriumIndex {
    public static void main(String[] args) {
        int[] nums = {-7, 1, 5, 2, -4, 3, 0};
        int total = 0;
        for (int num : nums) total += num;
        int leftSum = 0;
        int found = -1;
        for (int i = 0; i < nums.length; i++) {
            if (leftSum == total - leftSum - nums[i]) {
                found = i;
                break;
            }
            leftSum += nums[i];
        }
        System.out.println(found == -1 ? "No equilibrium index" : "Equilibrium index: " + found);
    }
}
