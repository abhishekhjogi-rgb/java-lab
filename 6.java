import java.util.Scanner;

// Custom Checked Exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class ATM {
    private double balance = 10000;

    public void withdraw(double amount) throws InsufficientBalanceException {
        // Unchecked exception using throw
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        // Custom checked exception
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance. Available balance: Rs. " + balance);
        }

        balance = balance - amount;
        System.out.println("\nWithdrawal Successful!");
        System.out.println("Amount Withdrawn: Rs. " + amount);
        System.out.println("Remaining Balance: Rs. " + balance);
    }

    public void checkBalance() {
        System.out.println("Current Balance: Rs. " + balance);
    }
}

public class ATMExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();

        try {
            System.out.println("===== ATM SYSTEM =====");
            atm.checkBalance();
            System.out.print("\nEnter withdrawal amount: ");
            double amount = sc.nextDouble();
            atm.withdraw(amount);
        } catch (InsufficientBalanceException e) {
            System.out.println("\nCustom Exception:");
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("\nInvalid Amount:");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("\nInvalid Input!");
            System.out.println("Please enter a numeric value.");
        } finally {
            System.out.println("\nThank you for using the ATM.");
            sc.close();
        }
    }
}
