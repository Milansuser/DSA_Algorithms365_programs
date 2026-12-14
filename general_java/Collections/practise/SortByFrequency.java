
package general_java.Collections.practise;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Comparator;

public class SortByFrequency {

    public static ArrayList<Integer> getSortByFrequency(ArrayList<Integer> list) {

        ArrayList<Integer> resultList = new ArrayList<>();

        HashMap<Integer, Integer> hashMap = new HashMap<>();

        // Step 1: Calculate frequency
        for (int value : list) {

            if (hashMap.containsKey(value)) {
                hashMap.put(value, hashMap.get(value) + 1);
            }
            else {
                hashMap.put(value, 1);
            }
        }

        // Step 2: Sort entries by frequency (descending)
        ArrayList<Map.Entry<Integer, Integer>> entries =
                new ArrayList<>(hashMap.entrySet());

        entries.sort((a, b) ->
                b.getValue().compareTo(a.getValue()));

        // Step 3: Add elements according to frequency
        for (Map.Entry<Integer, Integer> entry : entries) {

            int element = entry.getKey();
            int frequency = entry.getValue();

            for (int i = 0; i < frequency; i++) {
                resultList.add(element);
            }
        }

        return resultList;
    }

    public static void main(String[] args) {

        ArrayList<Integer> arrayList = new ArrayList<>();

        arrayList.add(5);
        arrayList.add(3);
        arrayList.add(5);
        arrayList.add(8);
        arrayList.add(5);
        arrayList.add(3);

        ArrayList<Integer> functionCall =
                getSortByFrequency(arrayList);

        System.out.println(functionCall);
    }
}
