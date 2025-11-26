package app;

import java.util.LinkedHashMap;
import java.util.Map;

public class Attendence {

    public static void main(String[] args) {

        System.out.println("============= ATTENDENCE SYSTEM =============\n");

        LinkedHashMap<Integer, String> attendance = new LinkedHashMap<>();

        // 10 in-built attendance values
        attendance.put(101, "Present");
        attendance.put(102, "Absent");
        attendance.put(103, "Present");
        attendance.put(104, "Absent");
        attendance.put(105, "Present");
        attendance.put(106, "Present");
        attendance.put(107, "Absent");
        attendance.put(108, "Present");
        attendance.put(109, "Absent");
        attendance.put(110, "Present");

        // Display attendance in insertion order
        System.out.println("Roll Number → Attendance Status");
        System.out.println("--------------------------------");
        attendance.forEach((roll, status) ->
                System.out.println(roll + " → " + status)
        );

        // Search for attendance
        int searchRoll = 107;
        System.out.println("\nSearching attendance for Roll " + searchRoll + ":");
        System.out.println(attendance.getOrDefault(searchRoll, "Roll Not Found"));
    }
}
