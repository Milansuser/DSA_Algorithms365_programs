
package general_java.Collections.practise;

import java.util.HashSet;

public class removeDuplicatesP {

    public static void removeDuplicatesFromArray(int[] array) {

        if (array == null) {
            System.out.println("Array is null");
            return;
        }

        if (array.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        //HashSet<Integer> sets = new HashSet<>();
        HashSet<Integer> sets = new HashSet<>();

        for (int i = 0; i < array.length; i++) {

            if (!sets.contains(array[i])) {
                sets.add(array[i]);
            }

        }

        display(sets);
    }

    public static void display(HashSet<Integer> sets) {
        for (int value : sets) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {

        //int[] array = {4, 2, 4, 1, 2};
        //int[] array = {2};
        //int[] array = null;
        //int[] array={0,0,0,0,0,0,0,0,0};
        //int[] array={-2,-3,-1,-5,-2};
        int[] array = {4, 2, 4, 1, 2,-2,-2,-3,-4,-5};



        removeDuplicatesFromArray(array);
    }
}
