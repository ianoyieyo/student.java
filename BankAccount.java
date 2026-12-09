package LAAB;

public class BankAccount {
     // ---------- Attributes (private = encapsulated) ----------
    private final String accountNumber;   // fixed once created
    private String accountHolder;
    private String accountType;           // "Savings" or "Current"
    private double balance;

    // ---------- 1. Default constructor ----------
    public BankAccount() {
        this.accountNumber = "UNASSIGNED";
        this.accountHolder = "UNKNOWN";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // ---------- 2. Parameterised constructor ----------
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double initialBalance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        validateAccountType(accountType);

        this.accountNumber = accountNumber.trim();
        this.accountHolder = accountHolder.trim();
        this.accountType = normaliseType(accountType);
        this.balance = initialBalance;
    }

    // ---------- 3. Getters ----------
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType()   { return accountType; }
    public double getBalance()       { return balance; }

    // ---------- 4. Setters (only where necessary) ----------
    // No setAccountNumber(): an account number must never change.
    // No setBalance(): balance changes only through deposit()/withdraw().
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {
        validateAccountType(accountType);
        this.accountType = normaliseType(accountType);
    }

    // ---------- 5. deposit() ----------
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be a positive amount.");
        }
        balance += amount;
        System.out.printf("Deposited %.2f. New balance: %.2f%n", amount, balance);
    }

    // ---------- 6. withdraw() ----------
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be a positive amount.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException(
                String.format("Insufficient funds. Available: %.2f, requested: %.2f",
                              balance, amount));
        }
        balance -= amount;
        System.out.printf("Withdrew %.2f. New balance: %.2f%n", amount, balance);
    }

    // ---------- 7. displayAccountDetails() ----------
    public void displayAccountDetails() {
        System.out.println("-----------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf ("Balance        : %.2f%n", balance);
        System.out.println("-----------------------------");
    }

    // ---------- Private helpers ----------
    private static void validateAccountType(String type) {
        if (type == null ||
            !(type.equalsIgnoreCase("Savings") || type.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }
    }

    private static String normaliseType(String type) {
        return type.equalsIgnoreCase("Savings") ? "Savings" : "Current";
    }
}
    

