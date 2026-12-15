public class PalindromeCheck {
    public static void main(String[] args) {
        String text = "Racecar";
        String cleaned = text.toLowerCase();
        boolean isPalindrome = true;
        int left = 0, right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println("\"" + text + "\" is a palindrome: " + isPalindrome);
    }
}
