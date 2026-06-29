package com.java21.examples;

import java.util.*;

public class SequencedCollectionsExample {

    public static void main(String[] args) {
        System.out.println("=== Sequenced Collections Examples ===\n");

        // Example 1: SequencedCollection Basics
        example1SequencedCollectionBasics();

        // Example 2: SequencedSet Operations
        example2SequencedSetOperations();

        // Example 3: SequencedMap Operations
        example3SequencedMapOperations();

        // Example 4: Reverse Order Access
        example4ReverseOrderAccess();

        // Example 5: Getting First and Last Elements
        example5FirstAndLastElements();

        // Example 6: Practical Use Cases
        example6PracticalUseCases();

        System.out.println("\n=== All examples completed ===");
    }

    // Example 1: SequencedCollection Basics
    public static void example1SequencedCollectionBasics() {
        System.out.println("Example 1: SequencedCollection Basics");

        // LinkedList implements SequencedCollection
        SequencedCollection<String> fruits = new LinkedList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");

        System.out.println("Original collection: " + fruits);

        // Add at specific positions
        fruits.addFirst("Avocado");
        System.out.println("After addFirst: " + fruits);

        fruits.addLast("Fig");
        System.out.println("After addLast: " + fruits);

        // Access elements
        System.out.println("First element: " + fruits.getFirst());
        System.out.println("Last element: " + fruits.getLast());
        System.out.println();
    }

    // Example 2: SequencedSet Operations
    public static void example2SequencedSetOperations() {
        System.out.println("Example 2: SequencedSet Operations");

        // LinkedHashSet implements SequencedSet (maintains insertion order)
        SequencedSet<Integer> numbers = new LinkedHashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("Original set: " + numbers);
        System.out.println("First element: " + numbers.getFirst());
        System.out.println("Last element: " + numbers.getLast());

        // Add first and last
        numbers.addFirst(5);
        numbers.addLast(55);
        System.out.println("After adding 5 and 55: " + numbers);

        // Remove first and last
        Integer removed = numbers.removeFirst();
        System.out.println("Removed first: " + removed);
        Integer removedLast = numbers.removeLast();
        System.out.println("Removed last: " + removedLast);
        System.out.println("Remaining set: " + numbers);
        System.out.println();
    }

    // Example 3: SequencedMap Operations
    public static void example3SequencedMapOperations() {
        System.out.println("Example 3: SequencedMap Operations");

        // LinkedHashMap implements SequencedMap (maintains insertion order)
        SequencedMap<String, Integer> scores = new LinkedHashMap<>();
        scores.put("Alice", 95);
        scores.put("Bob", 87);
        scores.put("Charlie", 92);
        scores.put("Diana", 89);

        System.out.println("Original map: " + scores);
        System.out.println("First entry: " + scores.firstEntry());
        System.out.println("Last entry: " + scores.lastEntry());

        // Access keys and values in order
        System.out.println("Keys in order: " + scores.sequencedKeySet());
        System.out.println("Values in order: " + scores.sequencedValues());
        System.out.println("Entries in order: " + scores.sequencedEntrySet());

        // Add first and last
        scores.putFirst("Zoe", 100);
        scores.putLast("Xavier", 88);
        System.out.println("After adding entries: " + scores);

        // Remove first and last
        Map.Entry<String, Integer> removed = scores.pollFirstEntry();
        System.out.println("Removed first: " + removed);
        Map.Entry<String, Integer> removedLast = scores.pollLastEntry();
        System.out.println("Removed last: " + removedLast);
        System.out.println("Remaining map: " + scores);
        System.out.println();
    }

    // Example 4: Reverse Order Access
    public static void example4ReverseOrderAccess() {
        System.out.println("Example 4: Reverse Order Access");

        SequencedCollection<String> colors = new LinkedList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        colors.add("Purple");

        System.out.println("Original order: " + colors);

        // Get reversed view
        SequencedCollection<String> reversed = colors.reversed();
        System.out.println("Reversed order: " + reversed);

        // Iterate in reverse
        System.out.println("Reverse iteration:");
        for (String color : reversed) {
            System.out.println("  - " + color);
        }
        System.out.println();
    }

    // Example 5: Getting First and Last Elements
    public static void example5FirstAndLastElements() {
        System.out.println("Example 5: Getting First and Last Elements");

        SequencedCollection<String> tasks = new LinkedList<>();
        tasks.add("Task 1");
        tasks.add("Task 2");
        tasks.add("Task 3");

        // Safe access with getFirst and getLast
        try {
            System.out.println("First task: " + tasks.getFirst());
            System.out.println("Last task: " + tasks.getLast());
        } catch (NoSuchElementException e) {
            System.out.println("Collection is empty");
        }

        // Remove and retrieve
        String firstTask = tasks.removeFirst();
        System.out.println("Removed first task: " + firstTask);
        System.out.println("Remaining: " + tasks);

        String lastTask = tasks.removeLast();
        System.out.println("Removed last task: " + lastTask);
        System.out.println("Remaining: " + tasks);

        // Handling empty collections
        SequencedCollection<String> empty = new LinkedList<>();
        try {
            empty.getFirst();
        } catch (NoSuchElementException e) {
            System.out.println("Error caught: Cannot get first element from empty collection");
        }
        System.out.println();
    }

    // Example 6: Practical Use Cases
    public static void example6PracticalUseCases() {
        System.out.println("Example 6: Practical Use Cases");

        // Use case 1: Queue with sequence access
        System.out.println("Use Case 1: Processing Queue (FIFO)");
        SequencedCollection<String> requests = new LinkedList<>();
        requests.add("Request 1");
        requests.add("Request 2");
        requests.add("Request 3");

        while (!requests.isEmpty()) {
            String request = requests.removeFirst();
            System.out.println("Processing: " + request);
        }
        System.out.println();

        // Use case 2: Stack with sequence access
        System.out.println("Use Case 2: Processing Stack (LIFO)");
        SequencedCollection<String> browser = new LinkedList<>();
        browser.add("Google");
        browser.add("GitHub");
        browser.add("StackOverflow");
        browser.add("ChatGPT");

        System.out.println("Current page: " + browser.getLast());
        while (!browser.isEmpty()) {
            String page = browser.removeLast();
            System.out.println("Back to: " + page);
        }
        System.out.println();

        // Use case 3: Sorted access with LinkedHashMap
        System.out.println("Use Case 3: Recent Activity Log");
        SequencedMap<String, String> activityLog = new LinkedHashMap<>();
        activityLog.put("2024-01-01", "Login");
        activityLog.put("2024-01-02", "Upload");
        activityLog.put("2024-01-03", "Download");
        activityLog.put("2024-01-04", "Logout");

        System.out.println("Most recent activity: " + activityLog.lastEntry());
        System.out.println("Oldest activity: " + activityLog.firstEntry());

        System.out.println("Activity timeline (newest to oldest):");
        for (Map.Entry<String, String> entry : activityLog.reversed().sequencedEntrySet()) {
            System.out.println("  " + entry.getKey() + " - " + entry.getValue());
        }
        System.out.println();

        // Use case 4: Deck of cards (practical example)
        System.out.println("Use Case 4: Deck of Cards");
        SequencedCollection<String> deck = new LinkedList<>();
        String[] suits = {"♠", "♥", "♦", "♣"};
        String[] ranks = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(rank + suit);
            }
        }

        System.out.println("Total cards: " + deck.size());
        System.out.println("Top card: " + deck.getFirst());
        System.out.println("Bottom card: " + deck.getLast());

        // Draw cards from top
        System.out.println("Drawing 5 cards:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  Drew: " + deck.removeFirst());
        }
        System.out.println("Remaining cards: " + deck.size());
        System.out.println();
    }
}