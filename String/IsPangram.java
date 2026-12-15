public class IsPangram {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps over the lazy dog";
        boolean[] present = new boolean[26];
        for (char ch : text.toLowerCase().toCharArray()) {
            if (ch >= 'a' && ch <= 'z') present[ch - 'a'] = true;
        }
        boolean pangram = true;
        for (boolean p : present) {
            if (!p) {
                pangram = false;
                break;
            }
        }
        System.out.println("Is pangram: " + pangram);
    }
}
