import java.util.Scanner;

/**
 * SimpleATMFinal.java
 * A beginner-friendly single-file ATM simulation that demonstrates:
 * - Variables, conditionals, loops (CO1)
 * - Arrays and simple search (CO2)
 * - A recursive search method (CO3)
 * - Basic transaction recording in a circular array (CO5) 
 *
 * Keep it simple for your first project.
 */
public class AtmSimulation {

    // --- Sample account data stored in parallel arrays (simple beginner approach) ---
    static String[] accountNumbers = { "1001", "1002", "1003" };
    static String[] accountPins    = { "1111", "2222", "3333" };
    static double[] accountBal     = { 1500.00, 780.50, 3200.00 };

    // For recording last 5 transactions in current session (positive = deposit, negative = withdraw)
    static double[] lastTx = new double[5];
    static int txIndex = 0;

    // Scanner (single instance for input)
    static Scanner sc = new Scanner(System.in);c

    public static void main(String[] args) {
        System.out.println("=== SIMPLE ATM (Final) ===");
        System.out.println("Available accounts: 1001, 1002, 1003 (use these to login)");

        // Ask for account number
        System.out.print("Enter your account number: ");
        String accNo = sc.nextLine().trim();

        // Use recursive search to find the account index
        int idx = recursiveSearch(accountNumbers, accNo, 0);
        if (idx == -1) {
            System.out.println("Account not found. Exiting.");
            return;
        }

        // PIN verification (simple, beginner-level)
        System.out.print("Enter PIN: ");
        String enteredPin = sc.nextLine().trim();
        if (!enteredPin.equals(accountPins[idx])) {
            System.out.println("Incorrect PIN. Access denied.");
            return;
        }

        System.out.println("Login successful. Welcome!");
        boolean sessionActive = true;

        // Menu loop
        while (sessionActive) {
            showMenu();
            int choice = readInt();

            if (choice == 1) {
                // Balance Inquiry
                System.out.println("Current Balance: " + format(accountBal[idx]));
            }
            else if (choice == 2) {
                // Withdrawal
                System.out.print("Enter amount to withdraw: ");
                double amt = readDouble();
                if (amt <= 0) {
                    System.out.println("Invalid amount!");
                } else if (amt > accountBal[idx]) {
                    System.out.println("Insufficient funds!");
                } else {
                    accountBal[idx] -= amt;
                    recordTransaction(-amt);
                    System.out.println("Withdrawal successful. New balance: " + format(accountBal[idx]));
                }
            }
            else if (choice == 3) {
                // Deposit
                System.out.print("Enter amount to deposit: ");
                double amt = readDouble();
                if (amt <= 0) {
                    System.out.println("Invalid amount!");
                } else {
                    accountBal[idx] += amt;
                    recordTransaction(+amt);
                    System.out.println("Deposit successful. New balance: " + format(accountBal[idx]));
                }
            }
            else if (choice == 4) {
                // Show last transactions (array demo)
                System.out.println("--- Last transactions (most recent first) ---");
                printLastTransactions();
            }
            else if (choice == 5) {
                // Demonstrate recursive search again (educational)
                System.out.print("Enter account number to search using recursion: ");
                String key = sc.nextLine().trim();
                int found = recursiveSearch(accountNumbers, key, 0);
                if (found >= 0) System.out.println("Account " + key + " found at index " + found);
                else System.out.println("Account " + key + " not found.");
            }
            else if (choice == 6) {
                // Exit
                sessionActive = false;
                System.out.println("Thank you! Session ended.");
            }
            else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }

    // -------------------------
    // Helper / Utility Methods
    // -------------------------

    // Print menu
    static void showMenu() {
        System.out.println();
        System.out.println("----- ATM MENU -----");
        System.out.println("1. Balance Inquiry");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Show Last Transactions (array demo)");
        System.out.println("5. Recursive Search Demo (accounts)");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    // Read integer safely
    static int readInt() {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    // Read double safely
    static double readDouble() {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    // Format currency-like output
    static String format(double v) {
        return String.format("%.2f", v);
    }

    // Record transaction into a circular array (lastTx)
    static void recordTransaction(double amt) {
        lastTx[txIndex] = amt;
        txIndex = (txIndex + 1) % lastTx.length; // circular index
    }

    // Print last transactions (most recent first)
    static void printLastTransactions() {
        // Print non-zero transactions, most recent first
        boolean any = false;
        for (int i = 0; i < lastTx.length; i++) {
            int pos = (txIndex - 1 - i);
            if (pos < 0) pos += lastTx.length;
            double val = lastTx[pos];
            if (val != 0.0) {
                any = true;
                if (val < 0) {
                    System.out.println("Withdraw: " + format(-val));
                } else {
                    System.out.println("Deposit: " + format(val));
                }
            }
        }
        if (!any) System.out.println("No transactions recorded yet.");
    }

    /**
     * Recursive linear search:
     * returns index of key in array arr starting from idx, or -1 if not found.
     */
    static int recursiveSearch(String[] arr, String key, int idx) {
        if (idx >= arr.length) return -1;        // base case: not found
        if (arr[idx].equals(key)) return idx;   // found
        return recursiveSearch(arr, key, idx + 1); // recursive step
    }
}
