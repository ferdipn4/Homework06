package h2;

public class h2_main {

    public static boolean compareArrays (int c[], int d[]){

        if (c == null || d == null) {
            return c == d;
        }
        if (c.length != d.length) {
            return false;
        }
        for (int i = 0; i < c.length; i++) {
            if (c[i] != d[i]) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {

    }
}
