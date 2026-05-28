package functionalinterfaces;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

/**
 * Real-world scenario: An online banking application with business rule checks.
 *
 * Java 8 ships with built-in Functional Interfaces in java.util.function:
 *   - Predicate<T>       -> takes T, returns boolean  (used for conditions/filters)
 *   - Function<T, R>     -> takes T, returns R         (used for transformations)
 *   - Consumer<T>        -> takes T, returns nothing   (used for side-effects like logging)
 *   - Supplier<T>        -> takes nothing, returns T   (used to produce/generate values)
 *   - BiFunction<T,U,R>  -> takes T and U, returns R  (used for combining two inputs)
 */
public class FunctionalInterfaceExample {

    public static void main(String[] args) {

        // --------------------------------------------------------
        // 1. Predicate<T> — Business rule: Is the account eligible for a loan?
        // --------------------------------------------------------
        Predicate<BankAccount> isLoanEligible = account ->
                account.getCreditScore() >= 700 && account.getBalance() >= 5000;

        List<BankAccount> accounts = Arrays.asList(
                new BankAccount("Alice", 750, 12000),
                new BankAccount("Bob",   600,  3000),
                new BankAccount("Carol", 720,  8000)
        );

        System.out.println("--- 1. Predicate: Loan Eligibility Check ---");
        accounts.stream()
                .filter(isLoanEligible)
                .forEach(a -> System.out.println(a.getOwner() + " is ELIGIBLE for a loan."));

        // --------------------------------------------------------
        // 2. Function<T, R> — Transform account number to masked display string
        // --------------------------------------------------------
        Function<String, String> maskAccountNumber = accNo ->
                "**** **** **** " + accNo.substring(accNo.length() - 4);

        System.out.println("\n--- 2. Function: Masking Account Numbers ---");
        String masked = maskAccountNumber.apply("1234567812345678");
        System.out.println("Masked account number: " + masked);

        // --------------------------------------------------------
        // 3. Consumer<T> — Log transaction details (side effect, no return value)
        // --------------------------------------------------------
        Consumer<BankAccount> auditLogger = account ->
                System.out.println("[AUDIT] Account: " + account.getOwner()
                        + " | Balance: $" + account.getBalance());

        System.out.println("\n--- 3. Consumer: Audit Trail Logging ---");
        accounts.forEach(auditLogger);

        // --------------------------------------------------------
        // 4. Supplier<T> — Generate reference codes for transactions (lazy evaluation)
        // --------------------------------------------------------
        Supplier<String> txnRefGenerator = () ->
                "TXN-" + System.currentTimeMillis();

        System.out.println("\n--- 4. Supplier: Transaction Reference Generation ---");
        System.out.println("Generated Ref: " + txnRefGenerator.get());
        System.out.println("Generated Ref: " + txnRefGenerator.get()); // fresh each call

        // --------------------------------------------------------
        // 5. BiFunction<T, U, R> — Calculate final loan amount after approval
        // --------------------------------------------------------
        BiFunction<BankAccount, Double, String> loanApproval = (account, interestRate) -> {
            double loanAmount = account.getBalance() * 2;
            double totalRepayable = loanAmount + (loanAmount * interestRate / 100);
            return account.getOwner() + " approved for $" + loanAmount
                    + " | Repayable: $" + totalRepayable;
        };

        System.out.println("\n--- 5. BiFunction: Loan Calculation ---");
        accounts.stream()
                .filter(isLoanEligible)
                .map(acc -> loanApproval.apply(acc, 7.5))
                .forEach(System.out::println);
    }
}

class BankAccount {
    private String owner;
    private int creditScore;
    private double balance;

    public BankAccount(String owner, int creditScore, double balance) {
        this.owner = owner;
        this.creditScore = creditScore;
        this.balance = balance;
    }

    public String getOwner() { return owner; }
    public int getCreditScore() { return creditScore; }
    public double getBalance() { return balance; }
}
