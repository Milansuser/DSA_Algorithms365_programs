package general_java.Collections;

import java.util.HashSet;
// 3
public class ThreeSum {

    static boolean hasTripletWithSum(int[] numbers, int target) {

        for (int i = 0; i < numbers.length; i++) {
            HashSet<Integer> seen = new HashSet<>();

            for (int j = i + 1; j < numbers.length; j++) {
                int needed = target - numbers[i] - numbers[j];

                if (seen.contains(needed)) {
                    return true;
                }
                seen.add(numbers[j]);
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