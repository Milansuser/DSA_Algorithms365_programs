package general_java.Collections;

import java.util.HashSet;

public class PairWithSum {

    static boolean hasPairWithSum(int[] numbers, int target) {
        HashSet<Integer> seen = new HashSet<>();

        for (int num : numbers) {
            int partner = target - num;                 // number needed to reach target

            if (seen.contains(partner)) {               // have we seen it before?
                System.out.println("Pair: " + partner + " + " + num + " = " + target);
                return true;
            }
            seen.add(num);                              // remember this number
        }
        return false;                                   // no pair found
    }

    public static void main(String[] args) {
        int[] numbers = {-1, -10, 9, 10, 15};
        int target = 5;

        System.out.println(hasPairWithSum(numbers, target));
    }
}
