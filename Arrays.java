// ---- CONDITIONAL STATEMENTS ----

// PIN verification
if (!enteredPin.equals(correctPin)) {
    System.out.println("Incorrect PIN. Access Denied.");
    return;
} else {
    System.out.println("PIN Verified Successfully!");
}

// Withdrawal condition
if (amount > balance) {
    System.out.println("Insufficient Balance!");
} else if (amount <= 0) {
    System.out.println("Invalid Amount!");
} else {
    balance -= amount;
    System.out.println("Withdrawal Successful!");
}

// Menu selection condition
if (choice == 1) {
    System.out.println("Your Balance: " + balance);
}
else if (choice == 2) {
    System.out.println("Withdraw Selected");
}
else if (choice == 3) {
    System.out.println("Deposit Selected");
}
else if (choice == 4) {
    sessionActive = false;
}
else {
    System.out.println("Invalid Choice! Try Again.");
}
