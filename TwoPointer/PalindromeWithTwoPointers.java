public class PalindromeWithTwoPointers {
    public static void main(String[] args) {
        String text = "A man, a plan, a canal: Panama";
        int left = 0;
        int right = text.length() - 1;
        boolean isPalindrome = true;
        while (left < right) {
            if (!Character.isLetterOrDigit(text.charAt(left))) {
                left++;
                continue;
            }
            if (!Character.isLetterOrDigit(text.charAt(right))) {
                right--;
                continue;
            }
            if (Character.toLowerCase(text.charAt(left)) != Character.toLowerCase(text.charAt(right))) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println("\"" + text + "\" is a palindrome: " + isPalindrome);
    }
}
