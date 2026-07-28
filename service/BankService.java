package service;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import model.Account;
import model.Customer;
import model.Transaction;
import util.AccountGenerator;
import util.FileManager;

import java.util.*;

public class BankService {

    // Collection Framework

    private HashMap<Integer, Account> accounts = new HashMap<>();

    private ArrayList<Transaction> transactions = new ArrayList<>();

    private Queue<String> pendingTransfers = new LinkedList<>();

    // Create Account

    public Account createAccount(Customer customer) {

        int accountNumber = AccountGenerator.generateAccountNumber();

        Account account = new Account(accountNumber, customer);

        accounts.put(accountNumber, account);

        return account;
    }

    // Find Account

    public Account getAccount(int accountNumber) {

        return accounts.get(accountNumber);

    }

    // Deposit

    public void deposit(int accountNumber, double amount)
            throws InvalidAmountException {

        if (amount <= 0)
            throw new InvalidAmountException("Amount must be greater than 0");

        Account account = accounts.get(accountNumber);

        if (account != null) {

            account.deposit(amount);

            Transaction t =
                    new Transaction("Deposit", amount);

            transactions.add(t);

            FileManager.save(t.toString());

        }

    }

    // Withdraw

    public void withdraw(int accountNumber, double amount)
            throws InvalidAmountException,
            InsufficientBalanceException {

        if (amount <= 0)
            throw new InvalidAmountException("Invalid Amount");

        Account account = accounts.get(accountNumber);

        if (account == null)
            return;

        boolean success = account.withdraw(amount);

        if (!success)
            throw new InsufficientBalanceException("Insufficient Balance");

        Transaction t =
                new Transaction("Withdraw", amount);

        transactions.add(t);

        FileManager.save(t.toString());

    }

    // Transfer Money

    public synchronized void transfer(
            int from,
            int to,
            double amount)

            throws InvalidAmountException,
            InsufficientBalanceException {

        pendingTransfers.offer("Transfer Started");

        withdraw(from, amount);

        deposit(to, amount);

        Transaction t =
                new Transaction("Transfer", amount);

        transactions.add(t);

        FileManager.save(t.toString());

        pendingTransfers.poll();

    }

    // Balance

    public void showBalance(int accountNumber) {

        Account account = accounts.get(accountNumber);

        if (account != null) {

            System.out.println(account);

        }

    }

    // Transaction History

    public void showTransactions() {

        System.out.println("\n========= HISTORY =========");

        for (Transaction t : transactions) {

            System.out.println(t);

        }

    }

}