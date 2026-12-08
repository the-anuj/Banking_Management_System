package banking;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bank {

    private Map<String, Account> accounts = new HashMap<>();

    private int accountCounter = 10001;

    public void createAccount(String name, BigDecimal initialBalance){
        String accountNumber = String.valueOf(accountCounter++);
        Account account = new Account(accountNumber, name, initialBalance);
        accounts.put(accountNumber,account);

        System.out.println("Account crated successfully!!");
        System.out.println("Your account number is: "+accountNumber);
    }

    public Account findAccount(String accountNumber){
        return accounts.get(accountNumber);
    }

    public void displayAllAccounts(){
        if(accounts.isEmpty()){
            System.out.println("No Account Found!!");
            return;
        }
        for(Account account: accounts.values()){
            account.displayAccountDetails();
            System.out.println("---------------------------");
        }
    }

    public void depositMoney(String accountNumber, BigDecimal amount) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        account.deposit(amount);

        addTransaction(
                accountNumber,
                "DEPOSIT",
                amount,
                "Money deposited"
        );
    }

    public void withdrawMoney(String accountNumber, BigDecimal amount) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        account.withdraw(amount);

        addTransaction(
                accountNumber,
                "WITHDRAW",
                amount,
                "Money withdrawn"
        );
    }

    public void transferMoney(
            String senderAccount,
            String receiverAccount,
            BigDecimal amount
    ) {

        Account sender = findAccount(senderAccount);
        Account receiver = findAccount(receiverAccount);

        if (sender == null || receiver == null) {
            System.out.println("Invalid account details!");
            return;
        }

        if (sender == receiver) {
            System.out.println("Same account transfer not allowed!");
            return;
        }

        try {

            sender.withdraw(amount);
            receiver.deposit(amount);

            addTransaction(
                    senderAccount,
                    "TRANSFER_OUT",
                    amount,
                    "Money transferred to " + receiverAccount
            );

            addTransaction(
                    receiverAccount,
                    "TRANSFER_IN",
                    amount,
                    "Money received from " + senderAccount
            );

            System.out.println("Transfer successful!");

        } catch (IllegalArgumentException e) {

            System.out.println("Transfer failed: " + e.getMessage());
        }
    }



    private List<Transaction> transactions = new ArrayList<>();

    private int transactionCounter = 1001;

    private void addTransaction(
            String accountNumber,
            String type,
            BigDecimal amount,
            String description
    ) {

        String transactionId = "TXN" + transactionCounter++;

        Transaction transaction = new Transaction(
                transactionId,
                accountNumber,
                type,
                amount,
                description
        );

        transactions.add(transaction);
    }


    public void showTransactionHistory(String accountNumber) {

        boolean found = false;

        for (Transaction transaction : transactions) {

            if (transaction.getAccountNumber().equals(accountNumber)) {

                transaction.displayTransaction();

                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found!");
        }
    }



}
