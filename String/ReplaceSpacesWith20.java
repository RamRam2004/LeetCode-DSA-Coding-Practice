public class ReplaceSpacesWith20 {
    public static void main(String[] args) {
        String text = "Mr John Smith";
        String result = text.replace(" ", "%20");
        System.out.println("Encoded: " + result);
    }
}
