import java.util.InputMismatchException;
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
        } else if (withdrawAmount <= 0) {
            System.out.println("Invalid Value to Withdraw");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public static void display() {
        System.out.println(getFormattedAccountDetails());
    }
    
    public static String getFormattedAccountDetails() {
        return String.format("Account Name: %s%nBalance: %.2f php%n", accountName, balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        System.out.println("\n===== BANKING SYSTEM =====");
        System.out.println("1. Display Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");

         do {
            try {
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
        
                switch (choice) {
                    case 1:
                        display();
                        break;
                    case 2:
                        try {
                            System.out.print("Deposit Amount: ");
                                double depositAmount = sc.nextDouble();
                            deposit(depositAmount);
                        } catch (InputMismatchException  e) {
                            System.out.println("Please Input a Valid Value");
                            sc.nextLine();
                        }
                        break;
                    case 3:
                        try {
                            System.out.print("Withdraw Amount: ");
                                double withdrawAmount = sc.nextDouble();
                            withdraw(withdrawAmount);
                        } catch (InputMismatchException  e) {
                            System.out.println("Please Input a Valid Value");
                            sc.nextLine();
                        }
                        break;
                    case 4:
                        System.out.println("Thank you for banking!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1 to 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid Choice, Please Input a Number from 1 - 4");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        } while (choice != 4);

        sc.close();
    }
}
