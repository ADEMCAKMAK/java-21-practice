package com.java21.examples;

import java.text.MessageFormat;
import java.util.Map;

public class StringTemplatesExample {

    public static void main(String[] args) {
        System.out.println("=== String Templates (practical + preview notes) ===\n");

        exampleUsingStringFormat();
        exampleUsingMessageFormat();
        exampleUsingStringBuilder();
        exampleUsingMapTemplateStyle();

        // Preview usage:
        // Uncomment the method call below and enable preview when compiling/running:
        // exampleUsingStringTemplatesPreview();

        System.out.println("\n=== Completed ===");
    }

    // Example: classic String.format
    public static void exampleUsingStringFormat() {
        System.out.println("Example: String.format");
        String name = "Alice";
        int unread = 5;
        String msg = String.format("Hello %s, you have %d unread messages.", name, unread);
        System.out.println(msg);

        double price = 12.5;
        int qty = 3;
        String receipt = String.format("%d x %.2f = %.2f", qty, price, qty * price);
        System.out.println(receipt);
        System.out.println();
    }

    // Example: MessageFormat (useful for locale-aware formatting)
    public static void exampleUsingMessageFormat() {
        System.out.println("Example: MessageFormat");
        String pattern = "User {0} has {1} new messages.";
        String formatted = MessageFormat.format(pattern, "Bob", 2);
        System.out.println(formatted);
        System.out.println();
    }

    // Example: manual templating with StringBuilder / concatenation
    public static void exampleUsingStringBuilder() {
        System.out.println("Example: StringBuilder (manual templating)");
        String user = "Carol";
        int points = 42;
        StringBuilder b = new StringBuilder();
        b.append("Player: ").append(user).append(" - Points: ").append(points);
        System.out.println(b.toString());
        System.out.println();
    }

    // Example: a simple map-based template replacement (tiny utility)
    public static void exampleUsingMapTemplateStyle() {
        System.out.println("Example: Simple map-based template replacement");
        String template = "Dear {name}, your order {orderId} is ready. Total: {total}.";
        Map<String, String> values = Map.of(
                "name", "Diana",
                "orderId", "A123",
                "total", "$19.99"
        );
        String result = simpleReplace(template, values);
        System.out.println(result);
        System.out.println();
    }

    // A very small utility for "{key}" replacement
    public static String simpleReplace(String template, Map<String, String> values) {
        String out = template;
        for (Map.Entry<String, String> e : values.entrySet()) {
            out = out.replace("{" + e.getKey() + "}", e.getValue());
        }
        return out;
    }

    /*
     * Preview examples: Java 21 String Templates (JEP 430) - commented out so file compiles
     *
     * If you have a JDK that supports the String Templates preview, you can try the examples
     * below by uncommenting the method call in main and running with --enable-preview.
     *
     * Example preview syntax (subject to change in future JDKs):
     *
     *   String name = "Eve";
     *   int unread = 7;
     *   // Template expression: STR."Hello \{name}, you have \{unread} unread messages."
     *
     *   // More advanced: expressions inside placeholders
     *   int qty = 4;
     *   double price = 3.5;
     *   // STR."Total: \{qty * price}"
     *
     *   // Raw templates (no escapes processed): RAW."This is raw: \{notInterpolated}"
     *
     * Note: exact syntax and API are preview/experimental. Use --enable-preview when compiling/running.
     */

    // Uncomment and run with --enable-preview to try these (if your JDK supports them).
    /*
    public static void exampleUsingStringTemplatesPreview() {
        // The code below is intentionally commented because it requires JDK preview support.
        // Replace the comment delimiters and run with --enable-preview to try it.

        String name = "Eve";
        int unread = 7;
        // Example template expression (preview, syntax may differ across builds):
        String msg = STR."Hello \{name}, you have \{unread} unread messages.";
        System.out.println(msg);

        int qty = 4;
        double price = 3.5;
        String receipt = STR."{qty} x {price} = \{qty * price}";
        System.out.println(receipt);

        // Raw template example (no escape processing)
        String raw = RAW."Literal backslash and braces: \{notInterpolated}";
        System.out.println(raw);
    }
    */

}