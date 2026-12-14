package general_java.Collections.practise;

import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {

        // 1. ArrayList: keeps order, allows duplicates
        List<String> fruits = new ArrayList<>();
        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Apple");
        System.out.println("ArrayList: " + fruits);

        Collections.sort(fruits);
        System.out.println("Sorted:    " + fruits);

        // 2. HashSet: no duplicates, no guaranteed order
        Set<String> uniqueFruits = new HashSet<>(fruits);
        System.out.println("HashSet:   " + uniqueFruits);

        // 3. HashMap: stores key-value pairs
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Ravi", 85);
        marks.put("Priya", 92);
        marks.put("Arun", 78);

        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // 4. Queue: first in, first out
        Queue<String> queue = new LinkedList<>();
        queue.add("First");
        queue.add("Second");
        System.out.println("Removed from queue: " + queue.poll());

        // 5. Stack behaviour: last in, first out
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        System.out.println("Popped from stack: " + stack.pop());
    }
}