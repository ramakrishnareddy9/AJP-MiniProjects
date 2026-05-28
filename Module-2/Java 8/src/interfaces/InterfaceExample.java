package interfaces;

public class InterfaceExample {
    public static void main(String[] args) {
        // Real-world scenario: Pluggable notification system where an API provides default behaviors
        Notification emailNotification = new EmailNotification("john.doe@example.com");
        
        // Using common logic defined as a default method in the interface
        emailNotification.log("Attempting to send an email alert...");
        
        // Using the overriden method abstract logic
        emailNotification.send("Server #42 is experiencing high load.");
        
        // Using a static method inside an interface (utility grouping)
        System.out.println("Powered by Notification Service: " + Notification.getVersion());
    }
}

// Interfaces in Java 8 can have static and default methods
interface Notification {
    // 1. Abstract method: MUST be implemented by subclasses
    void send(String message);

    // 2. Default method: Can be used as-is or optionally overridden
    default void log(String info) {
        System.out.println("[AUDIT LOG]: " + info);
    }

    // 3. Static method: Belongs to the interface itself, acting as a utility
    static String getVersion() {
        return "v2.0 (NextGen Alerts)";
    }
}

class EmailNotification implements Notification {
    private String emailAddress;

    public EmailNotification(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void send(String message) {
        System.out.println("Email successfully dispatched to " + emailAddress + " | Message: " + message);
    }
}
