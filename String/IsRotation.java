public class IsRotation {
    public static void main(String[] args) {
        String s1 = "waterbottle";
        String s2 = "erbottlewat";
        boolean rotation = s1.length() == s2.length() && (s1 + s1).contains(s2);
        System.out.println("Is rotation: " + rotation);
    }
}
