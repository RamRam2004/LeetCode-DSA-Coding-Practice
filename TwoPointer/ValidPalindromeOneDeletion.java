public class ValidPalindromeOneDeletion {
    public static void main(String[] args) {
        String s = "abca";
        System.out.println("Palindrome after at most one deletion: " + canBePalindrome(s, 0, s.length() - 1, true));
    }

    static boolean canBePalindrome(String s, int left, int right, boolean canDelete) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                if (!canDelete) return false;
                return isPalin(s, left + 1, right) || isPalin(s, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    static boolean isPalin(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }
}
