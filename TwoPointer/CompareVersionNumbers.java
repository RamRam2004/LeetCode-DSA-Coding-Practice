public class CompareVersionNumbers {
    public static void main(String[] args) {
        String v1 = "1.01", v2 = "1.001";
        String[] a = v1.split("\\."), b = v2.split("\\.");
        int result = 0;
        for (int i = 0; i < Math.max(a.length, b.length) && result == 0; i++) {
            int x = i < a.length ? Integer.parseInt(a[i]) : 0;
            int y = i < b.length ? Integer.parseInt(b[i]) : 0;
            result = Integer.compare(x, y);
        }
        String meaning = result == 0 ? "equal" : (result > 0 ? "greater" : "smaller");
        System.out.println(v1 + " is " + meaning + " than " + v2);
    }
}
