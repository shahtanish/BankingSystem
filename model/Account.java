package model;

public class Account {

 private int accountNumber;
 private Customer customer;
 private double balance;

 public Account(int accountNumber, Customer customer) {
  this.accountNumber = accountNumber;
  this.customer = customer;
  this.balance = 0;
 }

 public synchronized void deposit(double amount) {
  balance += amount;
 }

 public synchronized boolean withdraw(double amount) {

  if (balance >= amount) {
   balance -= amount;
   return true;
  }

  return false;
 }

 public int getAccountNumber() {
  return accountNumber;
 }

 public Customer getCustomer() {
  return customer;
 }

 public synchronized double getBalance() {
  return balance;
 }

 @Override
 public String toString() {

  return "Account No : "
          + accountNumber
          + "\nCustomer : "
          + customer.getName()
          + "\nBalance : ₹"
          + balance;
 }
}