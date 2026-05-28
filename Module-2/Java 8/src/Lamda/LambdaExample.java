package Lamda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LambdaExample {
    public static void main(String[] args) {
        // Real-world scenario: Filtering and processing an e-commerce order list
        List<Order> orders = new ArrayList<>(Arrays.asList(
                new Order("Laptop", 1200.0, "SHIPPED"),
                new Order("Phone", 800.0, "PENDING"),
                new Order("Headphones", 150.0, "PENDING")
        ));

        System.out.println("--- Pending Orders ---");
        // 1. Using lambda to filter (remove) shipped orders
        orders.removeIf(order -> order.getStatus().equals("SHIPPED"));
        
        // 2. Using lambda to print the remaining orders
        orders.forEach(order -> System.out.println(order.getProduct() + ": $" + order.getPrice()));
        
        // 3. Using lambda to create a thread that processes payment
        Runnable paymentProcessor = () -> {
            System.out.println("\nProcessing payments for " + orders.size() + " orders...");
            // Processing logic simulated...
            System.out.println("Payments processed successfully.");
        };
        new Thread(paymentProcessor).start();
    }
}

class Order {
    private String product;
    private double price;
    private String status;

    public Order(String product, double price, String status) {
        this.product = product;
        this.price = price;
        this.status = status;
    }

    public String getProduct() { return product; }
    public double getPrice() { return price; }
    public String getStatus() { return status; }
}
