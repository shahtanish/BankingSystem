import model.Account;
import model.Customer;
import service.BankService;
import threading.TransferThread;
import java.util.Scanner;
import exception.InvalidAmountException;
import exception.InsufficientBalanceException;


public class BankApplication {

  public static void main(String[] args)
          throws Exception {

    Scanner sc = new Scanner(System.in);

    BankService bank = new BankService();

    Customer c1 =
            new Customer(1,"Tanish","9876543210");

    Customer c2 =
            new Customer(2,"Rahul","9999999999");

    Account a1 =
            bank.createAccount(c1);

    Account a2 =
            bank.createAccount(c2);

    bank.deposit(a1.getAccountNumber(),10000);

    while(true){

      System.out.println();

      System.out.println("========= BANK =========");

      System.out.println("1 Deposit");

      System.out.println("2 Withdraw");

      System.out.println("3 Transfer");

      System.out.println("4 Balance");

      System.out.println("5 History");

      System.out.println("6 Thread Demo");

      System.out.println("7 Exit");

      int choice = sc.nextInt();

      switch(choice){

        case 1:

          try {
            bank.deposit(a1.getAccountNumber(),
                    sc.nextDouble());
          } catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
          }
          break;

        case 2:

          System.out.print("Amount : ");

          bank.withdraw(a1.getAccountNumber(),
                  sc.nextDouble());

          break;

        case 3:

          System.out.print("Amount : ");

          bank.transfer(
                  a1.getAccountNumber(),
                  a2.getAccountNumber(),
                  sc.nextDouble());

          break;

        case 4:

          bank.showBalance(a1.getAccountNumber());

          bank.showBalance(a2.getAccountNumber());

          break;

        case 5:

          bank.showTransactions();

          break;

          case 6:

            Runnable task1 = new TransferThread(
                    bank,
                    a1.getAccountNumber(),
                    a2.getAccountNumber(),
                    1000);

            Runnable task2 = new TransferThread(
                    bank,
                    a1.getAccountNumber(),
                    a2.getAccountNumber(),
                    1500);

            Thread t1 = new Thread(task1);
            Thread t2 = new Thread(task2);

            t1.start();
            t2.start();

            t1.join();
            t2.join();

          break;

        case 7:

          System.out.println("Thank You");

          System.exit(0);

      }

    }

  }

}