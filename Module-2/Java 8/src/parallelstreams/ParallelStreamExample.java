package parallelstreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.LongStream;

/**
 * Real-world scenario: Fraud detection on millions of credit card transactions.
 *
 * Parallel Streams use the ForkJoin framework under the hood to split work
 * across available CPU cores automatically. Key API methods:
 *   - collection.parallelStream()   -> create a parallel stream
 *   - stream.parallel()             -> convert existing stream to parallel
 *   - LongStream.rangeClosed()      -> generate a range of numbers
 *
 * IMPORTANT RULE: Only use parallelStream() when:
 *   1. The dataset is LARGE (thousands+ elements)
 *   2. Operations are CPU-intensive and stateless (no shared mutable state)
 *   For small lists, sequential streams are actually faster.
 */
public class ParallelStreamExample {

    static final double FRAUD_THRESHOLD = 10000.0;

    public static void main(String[] args) {

        // Simulate a large set of credit card transactions
        List<Transaction> transactions = Arrays.asList(
                new Transaction("TXN001", "Alice",   250.0,   "POS"),
                new Transaction("TXN002", "Bob",     15000.0, "ONLINE"),  // suspicious!
                new Transaction("TXN003", "Carol",   80.0,    "POS"),
                new Transaction("TXN004", "Dave",    12500.0, "ATM"),     // suspicious!
                new Transaction("TXN005", "Eve",     340.0,   "POS"),
                new Transaction("TXN006", "Frank",   9999.0,  "ONLINE"),
                new Transaction("TXN007", "Grace",   25000.0, "ONLINE"),  // suspicious!
                new Transaction("TXN008", "Hank",    500.0,   "ATM"),
                new Transaction("TXN009", "Iris",    18750.0, "ONLINE"),  // suspicious!
                new Transaction("TXN010", "Jake",    120.0,   "POS")
        );

        // --------------------------------------------------------
        // 1. Parallel Stream — Fraud detection across all transactions concurrently
        // --------------------------------------------------------
        System.out.println("--- 1. Parallel Fraud Detection ---");
        long startParallel = System.currentTimeMillis();

        List<String> flaggedIds = transactions.parallelStream()
                .filter(t -> t.getAmount() > FRAUD_THRESHOLD)   // check threshold
                .peek(t -> System.out.println("[Thread: "
                        + Thread.currentThread().getName()       // shows parallel threads!
                        + "] Flagging: " + t.getTxnId()))
                .map(Transaction::getTxnId)
                .toList();

        long endParallel = System.currentTimeMillis();
        System.out.println("Flagged transactions: " + flaggedIds);
        System.out.println("Parallel processing time: " + (endParallel - startParallel) + "ms");

        // --------------------------------------------------------
        // 2. Performance benchmark: Sequential vs Parallel for heavy computation
        //    (Summing 1 to 100 million)
        // --------------------------------------------------------
        System.out.println("\n--- 2. Sequential vs Parallel: Large Sum Computation ---");

        long seqStart = System.currentTimeMillis();
        long sequentialSum = LongStream.rangeClosed(1, 100_000_000L).sum();
        long seqEnd = System.currentTimeMillis();
        System.out.println("Sequential sum: " + sequentialSum + " | Time: " + (seqEnd - seqStart) + "ms");

        long parStart = System.currentTimeMillis();
        long parallelSum = LongStream.rangeClosed(1, 100_000_000L).parallel().sum();
        long parEnd = System.currentTimeMillis();
        System.out.println("Parallel   sum: " + parallelSum   + " | Time: " + (parEnd - parStart) + "ms");

        System.out.println("\n(Both sums must be equal: " + (sequentialSum == parallelSum) + ")");

        // --------------------------------------------------------
        // 3. Safe Aggregation with parallelStream — Total flagged amount
        // --------------------------------------------------------
        System.out.println("\n--- 3. Total Amount in Flagged Transactions ---");
        double totalFlagged = transactions.parallelStream()
                .filter(t -> t.getAmount() > FRAUD_THRESHOLD)
                .mapToDouble(Transaction::getAmount)
                .sum();  // reduce() is also safe for associative operations
        System.out.printf("Total value at risk: $%,.2f%n", totalFlagged);
    }
}

class Transaction {
    private String txnId;
    private String customer;
    private double amount;
    private String channel;

    public Transaction(String txnId, String customer, double amount, String channel) {
        this.txnId = txnId;
        this.customer = customer;
        this.amount = amount;
        this.channel = channel;
    }

    public String getTxnId() { return txnId; }
    public String getCustomer() { return customer; }
    public double getAmount() { return amount; }
    public String getChannel() { return channel; }
}
