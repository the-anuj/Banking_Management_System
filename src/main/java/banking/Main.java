package banking;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("   BANKING MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Check Account Details");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Transfer Money");
            System.out.println("7. Transaction History");
            System.out.println("8. Exit");
            System.out.print("\nEnter your choice: ");

            String choice = sc.nextLine();

            try {

                switch (choice) {

                    case "1":
                        System.out.print("Enter customer name: ");
                        String name = sc.nextLine();
                        if (name.trim().isEmpty()) {
                            System.out.println("Name cannot be empty!");
                            break;
                        }

                        System.out.print("Enter initial balance: ");
                        BigDecimal initialBalance = new BigDecimal(sc.nextLine());

                        bank.createAccount(name, initialBalance);
                        break;

                    case "2":
                        bank.displayAllAccounts();
                        break;

                    case "3":

                        System.out.print("Enter account number: ");
                        String searchAccount = sc.nextLine();

                        Account account = bank.findAccount(searchAccount);

                        if (account != null) {
                            account.displayAccountDetails();
                        } else {
                            System.out.println("Account not found!");
                        }
                        break;

                    case "4":
                        System.out.print("Enter account number: ");
                        String depositAccount = sc.nextLine();
                        System.out.print("Enter deposit amount: ");
                        BigDecimal depositAmount = new BigDecimal(sc.nextLine());

                        bank.depositMoney(depositAccount, depositAmount);
                        break;

                    case "5":

                        System.out.print("Enter account number: ");
                        String withdrawAccount = sc.nextLine();
                        System.out.print("Enter withdrawal amount: ");
                        BigDecimal withdrawAmount = new BigDecimal(sc.nextLine());

                        bank.withdrawMoney(withdrawAccount, withdrawAmount);
                        break;

                    case "6":

                        System.out.print("Enter sender account number: ");
                        String sender = sc.nextLine();

                        System.out.print("Enter receiver account number: ");
                        String receiver = sc.nextLine();

                        System.out.print("Enter transfer amount: ");
                        BigDecimal transferAmount = new BigDecimal(sc.nextLine());

                        bank.transferMoney(sender, receiver, transferAmount);

                        break;

                    case "7":

                        System.out.print("Enter account number: ");
                        String historyAccount = sc.nextLine();

                        bank.showTransactionHistory(historyAccount);

                        break;

                    case "8":

                        System.out.println("Thank you for using our banking system!");

                        running = false;

                        break;
                    default:
                        System.out.println("Invalid choice! Try again.");

                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            }

        }

        sc.close();

    }
}
