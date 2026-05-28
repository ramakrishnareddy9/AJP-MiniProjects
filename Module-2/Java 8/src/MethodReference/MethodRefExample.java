package MethodReference;

import java.util.Arrays;
import java.util.List;

public class MethodRefExample {
    public static void main(String[] args) {
        // Real-world scenario: Data transformation and processing pipelining
        List<String> userIds = Arrays.asList("USR-123", "USR-456", "USR-789");
        
        System.out.println("--- 1. Static Method Reference ---");
        // Using lambda: userIds.forEach(id -> System.out.println(id));
        // Method reference ClassName::staticMethod makes it much cleaner
        userIds.forEach(System.out::println); 
        
        System.out.println("\n--- 2. Instance Method Reference of a Particular Object ---");
        AuditLogger logger = new AuditLogger();
        
        // Method reference Instance::methodName
        // Passes each element to the logger's log method
        userIds.forEach(logger::log);
        
        System.out.println("\n--- 3. Constructor Reference ---");
        // Mapping string IDs to UserProfile instances dynamically
        // ClassName::new maps string -> new ClassName(string)
        userIds.stream()
               .map(UserProfile::new)
               .forEach(profile -> System.out.println("Instantiated profile object for ID: " + profile.getId()));
    }
}

class AuditLogger {
    public void log(String message) {
        System.out.println("[AUDIT]: Tracking access for " + message);
    }
}

class UserProfile {
    private String id;
    public UserProfile(String id) { this.id = id; }
    public String getId() { return id; }
}
