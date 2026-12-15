public class MostFrequentCharacter {
    public static void main(String[] args) {
        String text = "success";
        int[] freq = new int[256];
        for (char ch : text.toCharArray()) freq[ch]++;
        char best = text.charAt(0);
        for (char ch : text.toCharArray()) {
            if (freq[ch] > freq[best]) best = ch;
        }
        System.out.println("Most frequent character: " + best + " (" + freq[best] + " times)");
    }
}
