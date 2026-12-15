import java.util.Set;
import java.util.TreeSet;

public class IntersectionOfArrays {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 4};
        int[] b = {2, 2, 4, 6};
        Set<Integer> setA = new TreeSet<>();
        for (int x : a) setA.add(x);
        Set<Integer> result = new TreeSet<>();
        for (int x : b) {
            if (setA.contains(x)) result.add(x);
        }
        System.out.println("Intersection: " + result);
    }
}
