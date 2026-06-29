package com.java21.examples;

import java.util.ArrayList;
import java.util.List;

public class RecordPatternsExample {

    // Define records for demonstration
    record Point(int x, int y) {}

    record Circle(Point center, int radius) {}

    record Rectangle(Point topLeft, Point bottomRight) {}

    record Color(int red, int green, int blue) {}

    record Shape(String name, Object geometry, Color color) {}

    public static void main(String[] args) {
        System.out.println("=== Record Patterns Examples ===\n");

        // Example 1: Simple Record Deconstruction
        example1SimpleDeconstruction();

        // Example 2: Nested Record Patterns
        example2NestedRecordPatterns();

        // Example 3: Record Patterns in Switch Expressions
        example3SwitchExpressions();

        // Example 4: Pattern Matching with Records
        example4PatternMatching();

        // Example 5: Record Patterns with Lists
        example5RecordPatternsWithLists();

        System.out.println("\n=== All examples completed ===");
    }

    // Example 1: Simple Record Deconstruction
    public static void example1SimpleDeconstruction() {
        System.out.println("Example 1: Simple Record Deconstruction");

        Point point = new Point(10, 20);

        // Old way (Java 17 and before)
        System.out.println("Old way: x = " + point.x() + ", y = " + point.y());

        // New way with record pattern (Java 21)
        if (point instanceof Point(int x, int y)) {
            System.out.println("New way: x = " + x + ", y = " + y);
            System.out.println("Distance from origin: " + Math.sqrt(x * x + y * y));
        }
        System.out.println();
    }

    // Example 2: Nested Record Patterns
    public static void example2NestedRecordPatterns() {
        System.out.println("Example 2: Nested Record Patterns");

        Circle circle = new Circle(new Point(5, 5), 10);

        // Destructure nested records
        if (circle instanceof Circle(Point(int centerX, int centerY), int radius)) {
            System.out.println("Circle center: (" + centerX + ", " + centerY + ")");
            System.out.println("Radius: " + radius);
            System.out.println("Area: " + (Math.PI * radius * radius));
        }
        System.out.println();
    }

    // Example 3: Record Patterns in Switch Expressions
    public static void example3SwitchExpressions() {
        System.out.println("Example 3: Record Patterns in Switch Expressions");

        List<Object> shapes = new ArrayList<>();
        shapes.add(new Point(3, 4));
        shapes.add(new Circle(new Point(0, 0), 5));
        shapes.add(new Rectangle(new Point(0, 0), new Point(10, 10)));

        for (Object shape : shapes) {
            String description = switch (shape) {
                case Point(int x, int y) ->
                        String.format("Point at (%d, %d)", x, y);

                case Circle(Point(int cx, int cy), int radius) ->
                        String.format("Circle centered at (%d, %d) with radius %d", cx, cy, radius);

                case Rectangle(Point(int x1, int y1), Point(int x2, int y2)) ->
                        String.format("Rectangle from (%d, %d) to (%d, %d)", x1, y1, x2, y2);

                default -> "Unknown shape";
            };
            System.out.println(description);
        }
        System.out.println();
    }

    // Example 4: Pattern Matching with Type Patterns
    public static void example4PatternMatching() {
        System.out.println("Example 4: Pattern Matching with Records");

        List<Object> data = new ArrayList<>();
        data.add(new Point(7, 8));
        data.add("Just a string");
        data.add(new Circle(new Point(1, 1), 3));
        data.add(42);

        for (Object item : data) {
            String info = switch (item) {
                case Point(int x, int y) when x > 5 && y > 5 ->
                        "Point in high quadrant: (" + x + ", " + y + ")";

                case Point(int x, int y) ->
                        "Point: (" + x + ", " + y + ")";

                case Circle(Point center, int radius) when radius > 2 ->
                        "Large circle with radius: " + radius;

                case String s ->
                        "String: " + s;

                case Integer i ->
                        "Integer: " + i;

                default ->
                        "Unknown type";
            };
            System.out.println(info);
        }
        System.out.println();
    }

    // Example 5: Record Patterns with Lists
    public static void example5RecordPatternsWithLists() {
        System.out.println("Example 5: Processing Records in Collections");

        List<Circle> circles = new ArrayList<>();
        circles.add(new Circle(new Point(0, 0), 5));
        circles.add(new Circle(new Point(10, 10), 15));
        circles.add(new Circle(new Point(5, 5), 3));

        System.out.println("Circles with area calculation:");
        for (Circle circle : circles) {
            if (circle instanceof Circle(Point(int x, int y), int radius)) {
                double area = Math.PI * radius * radius;
                System.out.printf("  Center: (%d, %d), Radius: %d, Area: %.2f%n", x, y, radius, area);
            }
        }

        System.out.println("\nLarge circles (radius > 5):");
        circles.stream()
                .filter(c -> c instanceof Circle(Point ignored, int radius) && radius > 5)
                .forEach(c -> {
                    if (c instanceof Circle(Point(int x, int y), int radius)) {
                        System.out.printf("  Circle at (%d, %d) with radius %d%n", x, y, radius);
                    }
                });
        System.out.println();
    }
}