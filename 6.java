import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class ATM {
    private double balance = 10000.0;

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance! Available balance: Rs. " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful! Amount withdrawn: Rs. " + amount);
        System.out.println("Remaining Balance: Rs. " + balance);
    }
}

public class ATMSystemDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();

        try {
            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();
            atm.withdraw(amount);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Input Error: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: Please enter a valid numeric amount.");
        } finally {
            System.out.println("Thank you for using the ATM service. Session closed.");
            sc.close();
        }
    }
}
