package banking;

import java.math.BigDecimal;

public class Account {
    private String accountNumber;
    private String accountHolderName;
    private BigDecimal balance;

    public Account(String accountNumber, String accountHolderName, BigDecimal initialBalance){
        if(initialBalance.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("Initial Balance can't be negative");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    public void deposit(BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }
        balance = balance.add(amount);
        System.out.println("Balance Deposited Successfully!!");

    }

    public void withdraw(BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Withdraw amount must be greater than zero");
        }

        if (amount.compareTo(balance) > 0) {
            throw new IllegalArgumentException(
                    "Insufficient balance!"
            );
        }

        balance = balance.subtract(amount);
        System.out.println("Amount Withdraw successfully!!");
    }

    public String getAccountNumber(){
        return accountNumber;
    }
    public String getAccountHolderName(){
        return accountHolderName;
    }
    public BigDecimal getBalance(){
        return balance;
    }

    public void displayAccountDetails(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: Rs. " + balance);
    }

}
