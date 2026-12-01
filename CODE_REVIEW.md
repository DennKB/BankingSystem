**1. Input Validation (Negative or Zero Deposits)**

Location: deposit(double a) (Lines 5–9)

Issue: The method does not validate if the deposit amount is greater than zero. Entering a negative number (e.g., -500) subtracts money from the balance, effectively acting as an unauthorized withdrawal. Entering 0 processes a meaningless transaction.

Recommendation: Add a check to ensure amount > 0 before modifying the balance; otherwise, display an error message.

**2. Logical Errors & Input Validation (Negative or Zero Withdrawals)**

Location: withdraw(double a) (Lines 10–17)

Issue: The condition if (a <= balance) allows negative numbers because any negative number is less than a positive balance. Withdrawing -200 results in balance - (-200), which actually adds money to the account.

Recommendation: Update the condition to check that the withdrawal amount is strictly positive (amount > 0 && amount <= balance).

**3. Exception Handling (Non-Numeric User Input)**

Location: main(String[] args) (Lines 30, 35, 39)

Issue: sc.nextInt() and sc.nextDouble() are used without any try-catch blocks or input type checks (sc.hasNextInt() / sc.hasNextDouble()). If a user enters letters or symbols (e.g., "abc"), the program crashes immediately with an InputMismatchException.

Recommendation: Implement exception handling or input validation loops to gracefully catch invalid data types and clear the scanner buffer.

**4. Encapsulation (Exposed Account Fields)**

Location: Class fields accountName and balance (Lines 3–4)

Issue: Both accountName and balance use default (package-private) access modifiers instead of private. Any other class in the same package can directly read or overwrite the account balance without going through deposit() or withdraw().

Recommendation: Declare all fields as private and provide controlled getter methods if external read access is needed.

**5. Naming Conventions (Non-Descriptive Identifiers)**

Location: deposit(double a), withdraw(double a), display(), and Scanner sc (Lines 5, 10, 18, 23)

Issue: Single-letter parameter names (a) and abbreviated variable names (sc) reduce code readability. Additionally, display() is vague and does not clearly state what is being displayed.

Recommendation: Rename parameters to amount, rename sc to scanner, and rename display() to displayAccountDetails().

**6. Software Reliability & Data Types (Floating-Point Precision for Currency)**

Location: static double balance = 1000; and method parameters (Lines 4, 5, 10)

Issue: Using double for monetary values can introduce floating-point rounding inaccuracies (e.g., $0.1 + $0.2 = $0.30000000000000004), leading to corrupted account balances over multiple transactions.

Recommendation: Use java.math.BigDecimal for currency representation and format outputs consistently (e.g., %.2f).

**7. Maintainability & Object-Oriented Design (Overuse of static)**

Location: Entire BankingSystem class (Lines 3–21)

Issue: All state (accountName, balance) and behavior (deposit, withdraw, display) are declared static. This restricts the application to a single hardcoded account and prevents instantiating multiple bank accounts.

Recommendation: Separate the domain logic into a BankAccount class with instance variables and instance methods, keeping BankingSystem focused on the CLI interface.

**8. Security (Hardcoded Sensitive Data & Missing Authentication)**

Location: static String accountName = "John"; and main menu (Lines 3, 25–45)

Issue: Account credentials/details are hardcoded directly in the source code, and there is no PIN, password, or account number verification before allowing balance inquiries or withdrawals.

Recommendation: Avoid hardcoding user data and implement a basic authentication check (e.g., PIN verification) before granting access to account operations.

**9. Code Formatting & Organization (Whitespace & Control Flow)**

Location: Entire file (Lines 1–47)

Issue: There are no blank lines separating fields, methods, and logical blocks inside main(), making the code dense and harder to scan. Furthermore, using a switch statement for menu selection would be cleaner than a long if-else if chain.

Recommendation: Add consistent blank lines between methods/sections, refactor the menu logic into a switch statement, and close the Scanner resource (scanner.close()) before exiting.

**10. Maintainability & Code Duplication (Repeated User Prompt Logic)**

Location: main(String[] args) (Lines 34–36 and Lines 38–40)

Issue: The prompt "Enter amount: " and sc.nextDouble() input reading are duplicated across both the Deposit (choice == 2) and Withdraw (choice == 3) branches.

Recommendation: Extract a helper method such as readTransactionAmount(Scanner scanner) to handle prompting and validating numeric input in one place.

**11. Testing (Lack of Unit Tests & Un-testable Architecture)**

Location: Project structure & BankingSystem.java

Issue: There are no automated unit tests (e.g., JUnit) verifying deposit, withdrawal, or boundary conditions. Because business logic is tightly coupled with System.out.println and static state, writing isolated tests is difficult.

Recommendation: Decouple calculation logic from console printing so methods return status/values that can be verified via unit tests covering normal, boundary, and error cases.

**12. Software Reliability (Unformatted Currency Output)**

Location: deposit(), withdraw(), and display() (Lines 8, 13, 20)

Issue: Balances are printed raw via string concatenation ("Balance: " + balance), which can output inconsistent decimal places (e.g., 1000.0 or 950.5 instead of 1000.00 or 950.50).

Recommendation: Use System.out.printf("Balance: $%.2f%n", balance) to ensure consistent financial formatting.
