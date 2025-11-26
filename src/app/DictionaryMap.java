package app;

import java.util.HashMap;
import java.util.Map;

public class DictionaryMap {

    public static void main(String[] args) {

        System.out.println("============= DICTIONARY SYSTEM =============\n");

        Map<String, String> dictionary = new HashMap<>();

        // Adding 10 dictionary words
        dictionary.put("Java", "A high-level, object-oriented programming language.");
        dictionary.put("Python", "An interpreted language known for simplicity.");
        dictionary.put("Class", "A blueprint for creating objects in OOP.");
        dictionary.put("Object", "An instance of a class containing properties and behavior.");
        dictionary.put("Interface", "A reference type with abstract methods.");
        dictionary.put("Variable", "A container that holds a value.");
        dictionary.put("Method", "A function defined inside a class.");
        dictionary.put("Constructor", "A special method used to initialize objects.");
        dictionary.put("Array", "A collection of similar data types.");
        dictionary.put("Compiler", "A tool that converts code into executable format.");

        // Display the dictionary
        System.out.println("Dictionary Words and Meanings:");
        dictionary.forEach((key, value) -> System.out.println(key + " → " + value));

        // Search for a word
        String searchWord = "Class";
        System.out.println("\nSearching for: " + searchWord);
        System.out.println("Meaning: " + dictionary.getOrDefault(searchWord, "Word not found!"));
    }
}
