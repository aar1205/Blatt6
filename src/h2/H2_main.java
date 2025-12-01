package h2;

public class H2_main {
    public static void main(String[] args) {

        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};

        System.out.println(compareArrays(a, b)); // falsch
        System.out.println(compareArrays(a, c)); // falsch
        System.out.println(compareArrays(a, d)); // falsch
        System.out.println(compareArrays(a, e)); // wahr
        System.out.println(compareArrays(e, a)); // wahR
        System.out.println(compareArrays(a, a)); // wahr
    }

    public static boolean compareArrays(int[] a, int[] b) {

        // länge checken 
        if (a.length != b.length) {
            return false;
        }
        
        // positionen und so
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}

