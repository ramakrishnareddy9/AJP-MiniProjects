package forEach;

import java.util.HashMap;
import java.util.Map;

public class ForEachExample {
    public static void main(String[] args) {
        // Real-world scenario: Sending customized promotional emails to users
        Map<String, String> userPreferences = new HashMap<>();
        userPreferences.put("alice@example.com", "Electronics");
        userPreferences.put("bob@example.com", "Books");
        userPreferences.put("charlie@example.com", "Clothing");

        System.out.println("--- Dispatching Emails ---");
        // Prior to Java 8, we'd use entrySet().iterator() or a for-loop over entrySet()
        // With Java 8 forEach on Map, we get direct access to Key and Value:
        userPreferences.forEach((email, category) -> {
            System.out.println("Sending email to: " + email);
            System.out.println("Content: Check out our newest " + category + "!\n");
        });
    }
}
