package app;

import java.util.Map;
import java.util.TreeMap;

public class Employee {

    public static void main(String[] args) {

        System.out.println("============= EMPLOYEE DIRECTORY =============\n");

        Map<Integer, String> employees = new TreeMap<>();

        // 10 employee records (sorted automatically)
        employees.put(501, "Aarav");
        employees.put(498, "Neha");
        employees.put(510, "Rehan");
        employees.put(503, "Simran");
        employees.put(499, "Kabir");
        employees.put(507, "Ishita");
        employees.put(512, "Rohan");
        employees.put(496, "Mira");
        employees.put(515, "Varun");
        employees.put(508, "Tanvi");

        // Display sorted directory
        System.out.println("Sorted Employee Directory:");
        employees.forEach((id, name) -> System.out.println("ID: " + id + " → Name: " + name));

        // Search for an employee
        int searchID = 507;
        System.out.println("\nSearching Employee ID " + searchID + ": " +
                employees.getOrDefault(searchID, "Not Found"));
    }
}
