package optional;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        // Real-world scenario: Processing user profiles from a database lookup 
        // to avoid NullPointerExceptions gracefully.
        
        System.out.println("--- Scenario 1: User Exists ---");
        Optional<User> foundUser = findUserById(101);
        
        // Instead of writing `if (user != null)`, we use ifPresent
        foundUser.ifPresent(user -> System.out.println("User is active: " + user.getName()));
        
        System.out.println("\n--- Scenario 2: User Missing ---");
        Optional<User> missingUser = findUserById(999);
        
        // Providing a fallback value/action if the user is missing
        String userName = missingUser.map(User::getName).orElse("Guest User");
        System.out.println("Welcome, " + userName);
        
        System.out.println("\n--- Scenario 3: Throw Exception on Missing Data ---");
        // Throwing an exception if not found (a very common pattern in Spring Boot REST APIs)
        try {
            missingUser.orElseThrow(() -> new RuntimeException("HTTP 404: User Profile not found in Database!"));
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
    
    // Simulating a database fetch that might fail to find a record
    private static Optional<User> findUserById(int id) {
        if (id == 101) {
            return Optional.of(new User("Alice"));
        }
        // Returns an empty Optional instead of returning null
        return Optional.empty();
    }
}

class User {
    private String name;
    public User(String name) { this.name = name; }
    public String getName() { return name; }
}
