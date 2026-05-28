package comparator;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Real-world scenario: A job portal ranking candidates for an opening.
 *
 * Java 8 overhauled Comparator with static factory methods and chaining:
 *   - Comparator.comparing()          -> sort by a key extractor function
 *   - .thenComparing()                -> chain secondary sort keys
 *   - .reversed()                     -> reverse any comparator
 *   - Comparator.naturalOrder()       -> ascending natural sort
 *   - Comparator.nullsLast/First()    -> safe null handling
 */
public class ComparatorExample {

    public static void main(String[] args) {

        List<Candidate> candidates = Arrays.asList(
                new Candidate("Alice",   "Backend",  8, 95000),
                new Candidate("Bob",     "Frontend", 3, 70000),
                new Candidate("Charlie", "Backend",  5, 80000),
                new Candidate("David",   "Frontend", 5, 75000),
                new Candidate("Eve",     "Backend",  8, 85000),
                new Candidate("Frank",   null,       2, 60000)  // unspecified role
        );

        // --------------------------------------------------------
        // 1. Sort by a single field: experience (ascending)
        // --------------------------------------------------------
        System.out.println("--- 1. Sort by Experience (Ascending) ---");
        candidates.stream()
                .sorted(Comparator.comparingInt(Candidate::getExperience))
                .forEach(c -> System.out.println(c.getName() + " | " + c.getExperience() + " yrs"));

        // --------------------------------------------------------
        // 2. Sort by experience DESCENDING, then alphabetically
        // --------------------------------------------------------
        System.out.println("\n--- 2. Sort by Experience (Desc) then Name (Asc) ---");
        candidates.stream()
                .sorted(Comparator.comparingInt(Candidate::getExperience)
                        .reversed()
                        .thenComparing(Candidate::getName))
                .forEach(c -> System.out.printf("%-8s | %d yrs | $%,d%n",
                        c.getName(), c.getExperience(), (int) c.getSalaryExpectation()));

        // --------------------------------------------------------
        // 3. Multi-criteria sort: Department → Experience → Salary
        //    (realistic recruiter shortlisting scenario)
        // --------------------------------------------------------
        System.out.println("\n--- 3. Multi-Field Sort: Dept → Exp → Salary ---");
        Comparator<Candidate> recruiterSort = Comparator
                .comparing(Candidate::getDept, Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparingInt(Candidate::getExperience).reversed()
                .thenComparingDouble(Candidate::getSalaryExpectation);

        candidates.stream()
                .sorted(recruiterSort)
                .forEach(c -> System.out.printf("%-8s | %-9s | %d yrs | $%,d%n",
                        c.getName(),
                        c.getDept() == null ? "N/A" : c.getDept(),
                        c.getExperience(),
                        (int) c.getSalaryExpectation()));

        // --------------------------------------------------------
        // 4. Find the top candidate using max()
        // --------------------------------------------------------
        System.out.println("\n--- 4. Top Candidate (Highest Experience) ---");
        Optional<Candidate> topCandidate = candidates.stream()
                .max(Comparator.comparingInt(Candidate::getExperience));
        topCandidate.ifPresent(c -> System.out.println("Selected: " + c.getName()
                + " with " + c.getExperience() + " years of experience."));
    }
}

class Candidate {
    private String name;
    private String dept;
    private int experience;
    private double salaryExpectation;

    public Candidate(String name, String dept, int experience, double salaryExpectation) {
        this.name = name;
        this.dept = dept;
        this.experience = experience;
        this.salaryExpectation = salaryExpectation;
    }

    public String getName() { return name; }
    public String getDept() { return dept; }
    public int getExperience() { return experience; }
    public double getSalaryExpectation() { return salaryExpectation; }
}
