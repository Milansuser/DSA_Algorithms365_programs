package general_java.Collections;

import java.util.HashSet;

public class FindDuplicates {

    // Finds and prints all duplicate values in the array
    static void printDuplicates(int[] numbers) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : numbers) {
            if (seen.contains(num)) {
                duplicates.add(num);   // seen before, so it is a duplicate
            } else {
                seen.add(num);         // first time, so remember it
            }
        }

        System.out.println(duplicates);
    }

    public static void main(String[] args) {
        int[] numbers = {4, 2, 7, 2, 9, 4, 4, 1};

        System.out.println("Duplicate values:");
        printDuplicates(numbers);
    }
}