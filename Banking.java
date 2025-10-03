import java.util.Scanner;

class BankAccount {
    private int accNumber;
    private double balance;
    private String accname;
    private int pin;

    BankAccount(int acc, String name, double bal, int p) {
        accNumber = acc;
        accname = name;
        balance = bal;
        pin = p;
    }

    public double getBalance(int enteredPin) {
        if (enteredPin == pin) {
            return balance;
        } else {
            System.out.println("Wrong PIN");
            return -1;
        }
    }

    public void deposit(double amount, int enteredPin) {
        if (enteredPin == pin) {
            if (amount > 0) {
                balance += amount;
                System.out.println("You added " + amount);
                System.out.println("Your balance is now " + balance);
            } else {
                System.out.println("Enter a valid amount");
            }
        } else {
            System.out.println("Wrong PIN");
        }
    }

    public void withdraw(double amount, int enteredPin) {
        if (enteredPin == pin) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("You took out " + amount);
                System.out.println("Your balance is now " + balance);
            } else {
                System.out.println("Invalid");
            }
        } else {
            System.out.println("Wrong PIN");
        }
    }
}

public class Banking{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(11100, "Kanishk", 5000000, 123456);

        while (true) {
            System.out.println("\n1. BALANCE");
            System.out.println("2. DEPOSIT");
            System.out.println("3. WITHDRAW");
            System.out.println("4. EXIT");
            System.out.print("Pick an option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter PIN: ");
                int pin = sc.nextInt();
                double bal = account.getBalance(pin);
                if (bal != -1) System.out.println("Your balance is " + bal);
            } 
            else if (choice == 2) {
                System.out.print("Enter PIN: ");
                int pin = sc.nextInt();
                System.out.print("Enter amount to put in: ");
                double amt = sc.nextDouble();
                account.deposit(amt, pin);
            } 
            else if (choice == 3) {
                System.out.print("Enter PIN: ");
                int pin = sc.nextInt();
                System.out.print("Enter amount to take out: ");
                double amt = sc.nextDouble();
                account.withdraw(amt, pin);
            } 
            else if (choice == 4) {
                System.out.println("EXITED");
                break;
            } 
            else {
                System.out.println("INVALIS");
            }
        }

        sc.close();
    }
}