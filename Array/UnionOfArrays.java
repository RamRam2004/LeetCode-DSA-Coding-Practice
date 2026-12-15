import java.util.Set;
import java.util.TreeSet;

public class UnionOfArrays {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {3, 4, 5};
        Set<Integer> union = new TreeSet<>();
        for (int x : a) union.add(x);
        for (int x : b) union.add(x);
        System.out.println("Union: " + union);
    }
}
