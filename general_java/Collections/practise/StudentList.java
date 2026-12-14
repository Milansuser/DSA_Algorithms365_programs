package general_java.Collections.practise;

import java.util.*;

public class StudentList {

    static class Student {
        String name;
        int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }

        public String toString() {
            return name + " (" + marks + ")";
        }
    }

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ravi", 85));
        students.add(new Student("Priya", 92));
        students.add(new Student("Arun", 34));
        students.add(new Student("Meena", 76));

        System.out.println("All students: " + students);

        // Sort by marks, highest first
        students.sort((a, b) -> Integer.compare(b.marks, a.marks));
        System.out.println("By marks:     " + students);
        System.out.println("Topper:       " + students.get(0));

        // Iterator: safely remove items while looping
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().marks < 40) {
                it.remove();
            }
        }
        System.out.println("Passed:       " + students);

        // TreeMap: keeps keys in sorted order
        Map<String, Integer> byName = new TreeMap<>();
        for (Student s : students) {
            byName.put(s.name, s.marks);
        }
        System.out.println("By name:      " + byName);
    }
}