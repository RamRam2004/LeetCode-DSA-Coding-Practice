public class ReverseVowelsOnly {
    public static void main(String[] args) {
        char[] chars = "hello world".toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            if ("aeiouAEIOU".indexOf(chars[left]) == -1) {
                left++;
            } else if ("aeiouAEIOU".indexOf(chars[right]) == -1) {
                right--;
            } else {
                char temp = chars[left];
                chars[left++] = chars[right];
                chars[right--] = temp;
            }
        }
        System.out.println("Vowels reversed: " + new String(chars));
    }
}
