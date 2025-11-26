package app;

import java.util.*;

public class IP {

    public static void main(String[] args) {

        System.out.println("========== IP ADDRESS SYSTEM ==========\n");

        // 10 IPs (with duplicates)
        String[] ipList = {
                "192.168.1.1", "192.168.1.5", "10.0.0.1",
                "192.168.1.1", "172.16.0.2", "10.0.0.1",
                "8.8.8.8", "8.8.4.4", "192.168.56.1", "127.0.0.1"
        };

        LinkedHashSet<String> set = new LinkedHashSet<>();

        System.out.println("Adding IP addresses:");
        for (String ip : ipList) {

            if (!isValidIP(ip)) {
                System.out.println("❌ Invalid IP → " + ip);
                continue;
            }

            boolean added = set.add(ip);
            System.out.println("→ " + ip + (added ? " added" : " (duplicate ignored)"));
        }

        System.out.println("\n===== UNIQUE VALID IPs =====");
        set.forEach(System.out::println);

        System.out.println("\nTotal Unique IPs = " + set.size());
    }

    // Validate IPv4
    static boolean isValidIP(String ip) {

        String[] parts = ip.split("\\.");

        if (parts.length != 4) return false;

        try {
            for (String p : parts) {
                int num = Integer.parseInt(p);
                if (num < 0 || num > 255) return false;
            }
        } catch (Exception e) {
            return false;
        }

        return true;
    }
}
