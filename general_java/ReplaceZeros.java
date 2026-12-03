package general_java;

public class ReplaceZeros {

    public static void moveLeadingZeros(int[] a) {
        int k = 0;

        if (a == null)
        {
            System.out.println("Array is null");
            return;
        }

        while (k < a.length && a[k] == 0)
        {
            k++;
        }
        for (int i = k; i < a.length; i++)
        {
            a[i - k] = a[i];
        }
        for (int i = a.length - k; i < a.length; i++)
        {
            a[i] = 0;
        }
    }

    public static void main(String[] args) {
        int[] a = {0,0,0,0,5,6,7,8};
        moveLeadingZeros(a);

        if (a == null) {
            return;
        }
        for (int i = 0; i < a.length; i++) {
            System.out.print(" " + a[i]);
        }
    }
}