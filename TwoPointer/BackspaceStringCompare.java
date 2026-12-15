public class BackspaceStringCompare {
    public static void main(String[] args) {
        String s = "ab#c", t = "ad#c";
        int i = s.length() - 1, j = t.length() - 1;
        boolean equal = true;
        while (true) {
            i = nextValid(s, i);
            j = nextValid(t, j);
            if (i < 0 || j < 0) {
                equal = (i < 0 && j < 0);
                break;
            }
            if (s.charAt(i) != t.charAt(j)) {
                equal = false;
                break;
            }
            i--;
            j--;
        }
        System.out.println("After backspaces, equal: " + equal);
    }

    static int nextValid(String str, int idx) {
        int skip = 0;
        while (idx >= 0) {
            if (str.charAt(idx) == '#') {
                skip++;
            } else if (skip > 0) {
                skip--;
            } else {
                break;
            }
            idx--;
        }
        return idx;
    }
}
