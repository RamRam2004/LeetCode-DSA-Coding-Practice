public class ReverseCharArrayInPlace {
    public static void main(String[] args) {
        char[] chars = "hello".toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            char t = chars[left];
            chars[left++] = chars[right];
            chars[right--] = t;
        }
        System.out.println("Reversed in place: " + new String(chars));
    }
}
