package app;

import java.util.*;

public class Hash {

    public static void main(String[] args) {

        System.out.println("========== UNIQUE NUMBER SYSTEM ==========\n");

        // 10 in-built numbers
        int[] values = {10, 20, 30, 20, 40, 50, 10, 60, 70, 80};

        HashSet<Integer> set = new HashSet<>();

        System.out.println("Adding values:");
        for (int n : values) {
            boolean added = set.add(n);
            System.out.println("→ " + n + (added ? " added" : " (duplicate ignored)"));
        }

        System.out.println("\nUnique Values = " + set.size());

        ArrayList<Integer> sorted = new ArrayList<>(set);
        Collections.sort(sorted);

        System.out.println("\n===== SORTED UNIQUE VALUES =====");
        sorted.forEach(System.out::println);
    }
}
