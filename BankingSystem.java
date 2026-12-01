import java.util.Scanner;

public class BankingSystem {

    static String accountName = "John";
    static double balance = 1000;

    public static void deposit(double a) {
        if (a <= 0) {
            
        }
        balance = balance + a;

        System.out.println("Deposit successful!");
        System.out.println("New Balance: " + balance);
    }

    public static void withdraw(double a) {

        if (a <= balance) {

            balance = balance - a;

            System.out.println("Withdrawal successful!");
            System.out.println("New Balance: " + balance);

        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public static void display() {
        System.out.println(getFormattedAccountDetails());
    }
    
    public String getFormattedAccountDetails() {
        return String.format("Account Name: %s%nBalance: $%.2f php", accountName, balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        try {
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
            } catch (IllegalArgumentException e) {
                System.out.println("Transaction failed: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
}
