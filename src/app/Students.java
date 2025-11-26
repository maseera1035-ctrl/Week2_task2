package app;

import java.util.*;

public class Students {

    private int id;
    private String name;
    private String course;
    private String city;
    private double marks;
    private int age;

    public Students(int id, String name, String course, String city, double marks, int age) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.city = city;
        this.marks = marks;
        this.age = age;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);  // ensures uniqueness by id
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Students)) return false;
        Students s = (Students) obj;
        return this.id == s.id;  // Duplicate id not allowed
    }

    @Override
    public String toString() {
        return "\n-----------------------------" +
                "\nID     : " + id +
                "\nName   : " + name +
                "\nCourse : " + course +
                "\nCity   : " + city +
                "\nMarks  : " + marks +
                "\nAge    : " + age +
                "\n-----------------------------";
    }

    public static void main(String[] args) {

        System.out.println("========== STUDENT RECORD SYSTEM ==========\n");

        HashSet<Students> data = new HashSet<>();

        //  IN-BUILT VALUES HERE
        data.add(new Students(101, "Alice", "Java", "Pune", 88.5, 20));
        data.add(new Students(102, "Bob", "Python", "Delhi", 92.0, 22));
        data.add(new Students(103, "Charlie", "C++", "Mumbai", 76.5, 21));
        data.add(new Students(104, "Diana", "Web Dev", "Surat", 85.0, 23));
        data.add(new Students(102, "Bob Duplicate", "Python", "Nagpur", 90.0, 25));  // DUPLICATE ID

        // ADDING MORE COMPLEX IN-BUILT DATA
        data.add(new Students(105, "Ethan", "AI/ML", "Hyderabad", 95.0, 24));
        data.add(new Students(106, "Fatima", "Cyber Security", "Chennai", 80.0, 22));

        //  DISPLAY ALL STUDENTS
        System.out.println("===== UNIQUE STUDENT RECORDS =====");
        for (Students s : data) {
            System.out.println(s);
        }

        //  COUNT STUDENTS
        System.out.println("\nTotal Unique Students = " + data.size());

        // SORTING STUDENTS BY MARKS (descending order)
        ArrayList<Students> list = new ArrayList<>(data);
        list.sort((a, b) -> Double.compare(b.marks, a.marks));

        System.out.println("\n===== STUDENTS SORTED BY MARKS (Highest → Lowest) =====");
        for (Students s : list) {
            System.out.println(s);
        }

        // FILTERING
        System.out.println("\n===== STUDENTS SCORING ABOVE 90 =====");
        list.stream()
                .filter(s -> s.marks > 90)
                .forEach(System.out::println);
    }
}
