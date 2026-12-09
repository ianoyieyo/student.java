package LAAB;

public class Main {
     public static void main(String[] args) {

        // 1. Creating objects using constructors
        System.out.println("=== 1. Creating accounts ===");
        BankAccount acc1 = new BankAccount("ACC001", "Ian Oyieyo", "Savings", 5000);
        BankAccount acc2 = new BankAccount("ACC002", "Mary Wanjiku", "Current", 12000);
        BankAccount acc3 = new BankAccount();           // default constructor
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
        acc3.displayAccountDetails();

        // 2. Accessing information using getters
        System.out.println("\n=== 2. Using getters ===");
        System.out.println("Account 1 holder  : " + acc1.getAccountHolder());
        System.out.println("Account 1 type    : " + acc1.getAccountType());
        System.out.println("Account 2 number  : " + acc2.getAccountNumber());
        System.out.println("Account 2 balance : " + acc2.getBalance());

        // 3. Modifying attributes using setters
        System.out.println("\n=== 3. Using setters ===");
        acc1.setAccountHolder("Ian Orare Oyieyo");
        acc2.setAccountType("Savings");
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // 4. Depositing money
        System.out.println("\n=== 4. Deposits ===");
        acc1.deposit(2500);
        acc2.deposit(800);

        // 5. Withdrawing money
        System.out.println("\n=== 5. Withdrawals ===");
        acc1.withdraw(1000);
        acc2.withdraw(3000);

        // 6. Handling invalid transactions
        System.out.println("\n=== 6. Invalid transactions ===");
        try { acc1.deposit(-500); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { acc1.withdraw(0); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { acc1.withdraw(999999); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { new BankAccount("", "No Number", "Savings", 100); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { new BankAccount("ACC009", "  ", "Savings", 100); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { new BankAccount("ACC010", "Negative Nick", "Current", -50); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        // Final state
        System.out.println("\n=== Final account details ===");
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
    }
    
}
