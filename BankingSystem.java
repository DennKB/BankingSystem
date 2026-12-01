import java.util.Scanner;

public class BankingSystem {

    private static String accountName = "John";
    private static double balance = 1000;

    public static void deposit(double depositAmount) {
        if (depositAmount <= 0) { // added check for whether 0 or a negative number is deposited
            System.out.println ("Invalid Amount to Deposit");
        } else {
            balance = balance + depositAmount;
    
            System.out.println("Deposit successful!");
            System.out.printf("New Balance: %.2f php%n", balance);
        }
    }

    public static void withdraw(double withdrawAmount) {

        if (withdrawAmount <= balance && withdrawAmount > 0) { // added check for zero and negative amount to be withdrawn
            balance = balance - withdrawAmount;

            System.out.println("Withdrawal successful!");
            System.out.printf("New Balance: %.2f php%n", balance);
        } else if (withdrawAmount == 0) {
            System.out.println("Unable to Withdraw 0");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public static void display() {
        System.out.println(getFormattedAccountDetails());
    }
    
    public String getFormattedAccountDetails() {
        return String.format("Account Name: %s%nBalance: %.2f php%n", accountName, balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
        try {
            do {
                switch (choice) {
                    case 1:
                        account.displayAccount();
                        break;
                    case 2:
                        double depositAmount = readValidDouble(sc, "Enter amount: ");
                        account.deposit(depositAmount);
                        break;
                    case 3:
                        double withdrawAmount = readValidDouble(sc, "Enter amount: ");
                        account.withdraw(withdrawAmount);
                        break;
                    case 4:
                        System.out.println("Thank you for banking!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1 to 4.");
                }
            } while (choice != 4);
            
        } catch (IllegalArgumentException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
}
