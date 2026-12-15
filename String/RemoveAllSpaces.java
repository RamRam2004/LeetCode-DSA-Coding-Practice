public class RemoveAllSpaces {
    public static void main(String[] args) {
        String text = "Remove all the spaces";
        String result = text.replaceAll("\\s", "");
        System.out.println("Without spaces: " + result);
    }
}
