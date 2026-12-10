package general_java.Collections;

import java.util.HashSet;
// 2
public class PairWithSum {

    static boolean hasPairWithSum(int[] numbers, int target) {
        HashSet<Integer> seen = new HashSet<>();

        for (int num : numbers) {
            int needed = target - num;

            if (seen.contains(needed)) {
                return true;
            }
            seen.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] numbers = {-1, -10, 9, 10, 15};
        int target = 5;

        System.out.println(hasPairWithSum(numbers, target));
    }
}
