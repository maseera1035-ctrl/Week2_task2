package app;

import java.util.*;

public class City {

    public static void main(String[] args) {

        System.out.println("========== CITY MANAGEMENT SYSTEM ==========\n");

        // 10 cities (with duplicates)
        String[] cityArr = {
                "Pune", "Mumbai", "Delhi", "Pune", "Chennai",
                "Hyderabad", "Surat", "Nagpur", "Kolkata", "Delhi"
        };

        LinkedHashSet<String> cities = new LinkedHashSet<>();

        System.out.println("Adding cities...");
        for (String c : cityArr) {
            boolean added = cities.add(c);
            System.out.println("→ " + c + (added ? " added" : " (duplicate)"));

        }

        System.out.println("\n===== UNIQUE CITIES =====");
        cities.forEach(System.out::println);

        ArrayList<String> sorted = new ArrayList<>(cities);
        Collections.sort(sorted);

        System.out.println("\n===== SORTED CITIES (A → Z) =====");
        sorted.forEach(System.out::println);


    }
}
