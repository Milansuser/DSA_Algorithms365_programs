package general_java.Collections;

import java.util.HashSet;

public class FindDuplicates {

    // Finds and prints all duplicate values in the array
    static void printDuplicates(int[] numbers) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : numbers)
        {
            // seen.add() returns false if num was already seen
            // duplicates.add() returns true only the first time
            if (!seen.add(num) && duplicates.add(num))
            {
                System.out.println(num);
            }
        }
    }

    public static void main(String[] args) {
        int[] numbers = {4, 2, 7, 2, 9, 4, 4, 1};

        System.out.println("Duplicate values:");
        printDuplicates(numbers);
    }
}