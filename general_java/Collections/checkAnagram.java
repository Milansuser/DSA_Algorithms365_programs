package general_java.Collections;

import java.util.HashMap;
import java.util.Map;

public class checkAnagram {

    static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        System.out.println("------------------------------------");

        Map<Character, Integer> count = new HashMap<>();

        for (char c : s.toCharArray()) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        for (char c : t.toCharArray()) {
            int remaining = count.getOrDefault(c, 0);
            if (remaining == 0) {
                return false;
            }
            count.put(c, remaining - 1);
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent"));
        System.out.println(isAnagram("hello", "world"));
        System.out.println(isAnagram("aab", "abb"));
    }
}

// add it to anagram