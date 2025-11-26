package app;

import java.util.HashMap;
import java.util.Map;

public class StudentMarks {

    public static void main(String[] args) {

        System.out.println("============= STUDENT MARKS SYSTEM =============\n");

        Map<Integer, Integer> marks = new HashMap<>();

        // 10 sample roll numbers with marks
        marks.put(101, 85);
        marks.put(102, 90);
        marks.put(103, 76);
        marks.put(104, 88);
        marks.put(105, 92);
        marks.put(106, 81);
        marks.put(107, 67);
        marks.put(108, 95);
        marks.put(109, 72);
        marks.put(110, 89);

        // Show all marks
        System.out.println("Student Marks:");
        marks.forEach((roll, mark) -> System.out.println("Roll: " + roll + " → Marks: " + mark));

        // Update marks of one student
        int rollToUpdate = 104;
        marks.put(rollToUpdate, 91);
        System.out.println("\nUpdated Marks for Roll " + rollToUpdate + ": " + marks.get(rollToUpdate));

        // Search for a student mark
        int searchRoll = 108;
        System.out.println("\nSearching Marks for Roll " + searchRoll);
        System.out.println("Marks: " + marks.getOrDefault(searchRoll, -1));
    }
}
