package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamExample {
    public static void main(String[] args) {
        // Real-world scenario: Processing big datasets like payroll and sales records
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Engineering", 120000),
                new Employee("Bob", "Sales", 60000),
                new Employee("Charlie", "Engineering", 95000),
                new Employee("David", "HR", 50000),
                new Employee("Eve", "Sales", 85000)
        );

        System.out.println("--- 1. Filter and Map (Transformation) ---");
        // Goal: Get names of Engineering employees earning >= 100,000
        List<String> topEngineers = employees.stream()
                .filter(e -> e.getDepartment().equals("Engineering")) // Keep only engineers
                .filter(e -> e.getSalary() >= 100000)                 // High earners
                .map(Employee::getName)                                // Extract names
                .collect(Collectors.toList());                         // Collect into a List
        System.out.println("Top Engineers: " + topEngineers);

        System.out.println("\n--- 2. Aggregation / Reduce ---");
        // Goal: Calculate total payroll expenditure for the company
        double totalPayroll = employees.stream()
                .mapToDouble(Employee::getSalary)                     // Extract salaries as primitive doubles
                .sum();                                                // Aggregate them
        System.out.println("Total Monthly Payroll: $" + totalPayroll);

        System.out.println("\n--- 3. Grouping Data (Like SQL Group By) ---");
        // Goal: Group employees by their respective departments
        Map<String, List<Employee>> employeesByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        
        employeesByDept.forEach((department, staffList) -> {
            System.out.print(department + " Department: ");
            staffList.forEach(e -> System.out.print(e.getName() + " "));
            System.out.println();
        });
    }
}

class Employee {
    private String name;
    private String department;
    private double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
}
