package com.java21.examples;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PatternMatchingExample {

    // Define classes and records for demonstration
    abstract static class Animal {
        String name;
        public Animal(String name) {
            this.name = name;
        }
    }

    static class Dog extends Animal {
        String breed;
        public Dog(String name, String breed) {
            super(name);
            this.breed = breed;
        }
    }

    static class Cat extends Animal {
        int lives;
        public Cat(String name, int lives) {
            super(name);
            this.lives = lives;
        }
    }

    static class Bird extends Animal {
        boolean canFly;
        public Bird(String name, boolean canFly) {
            super(name);
            this.canFly = canFly;
        }
    }

    record Person(String name, int age) {}
    record Employee(String name, int age, String department) {}

    public static void main(String[] args) {
        System.out.println("=== Pattern Matching Examples ===\n");

        // Example 1: instanceof Pattern Matching
        example1InstanceofPatterns();

        // Example 2: Pattern Matching with Multiple Types
        example2MultipleTypePatterns();

        // Example 3: Switch Pattern Matching
        example3SwitchPatterns();

        // Example 4: Guard Clauses (when conditions)
        example4GuardClauses();

        // Example 5: Null Pattern Matching
        example5NullPatterns();

        // Example 6: Pattern Matching with Collections
        example6CollectionPatterns();

        System.out.println("\n=== All examples completed ===");
    }

    // Example 1: instanceof Pattern Matching
    public static void example1InstanceofPatterns() {
        System.out.println("Example 1: instanceof Pattern Matching");

        // Old way (Java 16 and before)
        Object obj = new Dog("Buddy", "Golden Retriever");
        if (obj instanceof Dog) {
            Dog dog = (Dog) obj;
            System.out.println("Old way: Dog named " + dog.name + " is a " + dog.breed);
        }

        // New way with pattern matching (Java 16+)
        if (obj instanceof Dog dog) {
            System.out.println("New way: Dog named " + dog.name + " is a " + dog.breed);
        }
        System.out.println();
    }

    // Example 2: Pattern Matching with Multiple Types
    public static void example2MultipleTypePatterns() {
        System.out.println("Example 2: Pattern Matching with Multiple Types");

        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog("Rex", "German Shepherd"));
        animals.add(new Cat("Whiskers", 9));
        animals.add(new Bird("Tweety", true));
        animals.add(new Dog("Spot", "Dalmatian"));

        for (Animal animal : animals) {
            // Pattern matching with different types
            if (animal instanceof Dog dog) {
                System.out.println("🐕 Dog: " + dog.name + " (" + dog.breed + ")");
            } else if (animal instanceof Cat cat) {
                System.out.println("🐱 Cat: " + cat.name + " (Lives: " + cat.lives + ")");
            } else if (animal instanceof Bird bird) {
                String flyStatus = bird.canFly ? "can fly" : "cannot fly";
                System.out.println("🦅 Bird: " + bird.name + " (" + flyStatus + ")");
            }
        }
        System.out.println();
    }

    // Example 3: Switch Pattern Matching
    public static void example3SwitchPatterns() {
        System.out.println("Example 3: Switch Pattern Matching");

        List<Object> objects = new ArrayList<>();
        objects.add(new Dog("Buddy", "Poodle"));
        objects.add(new Cat("Mittens", 7));
        objects.add(new Bird("Polly", true));
        objects.add("Just a string");
        objects.add(42);
        objects.add(3.14);

        for (Object obj : objects) {
            String result = switch (obj) {
                case Dog dog -> "Dog named " + dog.name;
                case Cat cat -> "Cat named " + cat.name + " with " + cat.lives + " lives";
                case Bird bird -> "Bird named " + bird.name;
                case String s -> "String: " + s;
                case Integer i -> "Integer: " + i;
                case Double d -> "Double: " + d;
                default -> "Unknown type";
            };
            System.out.println(result);
        }
        System.out.println();
    }

    // Example 4: Guard Clauses (when conditions)
    public static void example4GuardClauses() {
        System.out.println("Example 4: Guard Clauses with Pattern Matching");

        List<Object> items = new ArrayList<>();
        items.add(new Person("Alice", 25));
        items.add(new Person("Bob", 17));
        items.add(new Employee("Charlie", 30, "Engineering"));
        items.add(new Employee("Diana", 22, "HR"));

        for (Object item : items) {
            String message = switch (item) {
                // Guard clause: only matches if age >= 18
                case Person person when person.age >= 18 ->
                        person.name + " is an adult";

                case Person person ->
                        person.name + " is a minor";

                // Guard clause for employees
                case Employee emp when emp.age >= 30 && "Engineering".equals(emp.department) ->
                        "Senior " + emp.name + " in " + emp.department;

                case Employee emp ->
                        emp.name + " works in " + emp.department;

                default -> "Unknown";
            };
            System.out.println(message);
        }
        System.out.println();
    }

    // Example 5: Null Pattern Matching
    public static void example5NullPatterns() {
        System.out.println("Example 5: Null Pattern Matching");

        List<Object> values = new ArrayList<>();
        values.add("Hello");
        values.add(null);
        values.add(42);
        values.add(null);
        values.add(new Dog("Fido", "Beagle"));

        for (Object value : values) {
            // Old way to check null
            /*
            if (value == null) {
                System.out.println("Value is null");
            }
            */

            // New way with pattern matching (Java 21)
            String result = switch (value) {
                case null -> "Value is null";
                case String s -> "String: " + s;
                case Integer i -> "Integer: " + i;
                case Dog dog -> "Dog: " + dog.name;
                default -> "Other type";
            };
            System.out.println(result);
        }
        System.out.println();
    }

    // Example 6: Pattern Matching with Collections
    public static void example6CollectionPatterns() {
        System.out.println("Example 6: Pattern Matching with Collections");

        // Type checking with proper handling
        Object data = new ArrayList<>(List.of(
                new Dog("Max", "Labrador"),
                new Cat("Luna", 6)
        ));

        // Check if it's a list
        if (data instanceof List<?> list) {
            System.out.println("List size: " + list.size());

            for (Object item : list) {
                if (item instanceof Dog dog) {
                    System.out.println("  - Dog: " + dog.name);
                } else if (item instanceof Cat cat) {
                    System.out.println("  - Cat: " + cat.name);
                }
            }
        }

        System.out.println("\nChecking specific types:");

        // Pattern matching with conditional logic
        Object num = 42;
        Object str = "test";

        if (num instanceof Integer i && i > 0) {
            System.out.println("Positive integer: " + i);
        }

        if (str instanceof String s && s.length() > 3) {
            System.out.println("Long string: " + s);
        }
        System.out.println();
    }

    // Bonus: Helper method showing practical use
    public static String describeObject(Object obj) {
        return switch (obj) {
            case null -> "null value";
            case String s when s.isBlank() -> "empty string";
            case String s -> "string of length " + s.length();
            case Integer i when i < 0 -> "negative integer";
            case Integer i -> "positive integer: " + i;
            case Double d -> "double: " + d;
            case Boolean b -> "boolean: " + b;
            case Dog dog -> "dog named " + dog.name;
            case Cat cat -> "cat named " + cat.name;
            default -> obj.getClass().getSimpleName();
        };
    }
}
