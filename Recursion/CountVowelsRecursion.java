public class CountVowelsRecursion {
    static int countVowels(String s, int i) {
        if (i == s.length()) return 0;
        int here = "aeiouAEIOU".indexOf(s.charAt(i)) != -1 ? 1 : 0;
        return here + countVowels(s, i + 1);
    }

    public static void main(String[] args) {
        String s = "recursion";
        System.out.println("Vowels in \"" + s + "\": " + countVowels(s, 0));
    }
}
