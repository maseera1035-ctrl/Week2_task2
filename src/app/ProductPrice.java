package app;

import java.util.*;

public class ProductPrice {

    public static void main(String[] args) {

        System.out.println("========== PRODUCT PRICE SYSTEM ==========\n");

        LinkedHashMap<String, Double> map = new LinkedHashMap<>();

        // (10 in-built items)
        map.put("Laptop", 55000.0);
        map.put("Keyboard", 1500.0);
        map.put("Mouse", 800.0);
        map.put("Monitor", 12000.0);
        map.put("Printer", 8500.0);
        map.put("Webcam", 2500.0);
        map.put("USB Drive", 600.0);
        map.put("Headphones", 2000.0);
        map.put("Router", 1800.0);
        map.put("Laptop", 55000.0); // Duplicate product name (ignored)

        System.out.println("===== PRODUCTS (Insertion Order) =====");
        map.forEach((k, v) -> System.out.println(k + " → ₹" + v));

        System.out.println("\n===== SORTED BY PRICE (Low → High) =====");
        map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(e -> System.out.println(e.getKey() + " → ₹" + e.getValue()));

        System.out.println("\n===== PRODUCTS ABOVE ₹5000 =====");
        map.entrySet().stream()
                .filter(e -> e.getValue() > 5000)
                .forEach(e -> System.out.println(e.getKey() + " → ₹" + e.getValue()));


    }
}
