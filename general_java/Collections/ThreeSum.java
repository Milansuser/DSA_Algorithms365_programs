package general_java.Collections;

import java.util.HashSet;

public class ThreeSum {

    static boolean hasTripletWithSum(int[] numbers, int target) {

        for (int i = 0; i < numbers.length - 2; i++) {

            HashSet<Integer> seen = new HashSet<>();   // fresh set for each first number

            // Find two more numbers after index i
            for (int j = i + 1; j < numbers.length; j++) {

                int needed = target - numbers[i] - numbers[j];   // third number required

                if (seen.contains(needed)) {
                    System.out.println("numbers : " + numbers[i] + ", " + needed + ", " + numbers[j]);
                    return true;
                }
                seen.add(numbers[j]);   // remember this number
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] numbers = {-1, -10, 9, 10, 15, 5};

        System.out.println(hasTripletWithSum(numbers, 0));
        System.out.println(hasTripletWithSum(numbers, 4));
    }
}