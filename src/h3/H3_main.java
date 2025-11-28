package h3;

public class H3_main {

    public static boolean compareArraysVal(int[] a, int[] b) {
    if (a == null || b == null) return a == b;
    if (a.length != b.length) return false;

    for (int i = 0; i < a.length; i++) {
        int value = a[i];
        int countA = 0;
        int countB = 0;


        for (int x = 0; x < a.length; x++) {
            if (a[x] == value) {
                countA++;
            }
            
        }

        for (int x = 0; x < b.length; x++) {
            if (b[x] == value) {
                countB++;
            }
        }
        if (countA != countB) {
            return false;
        }
    }

    return true;
}
    public static void main(String[] args) {

    }
}
