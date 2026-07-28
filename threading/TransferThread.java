package threading;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import service.BankService;


public class TransferThread implements Runnable {

    private BankService bankService;
    private int fromAccount;
    private int toAccount;
    private double amount;

    public TransferThread(BankService bankService,
                          int fromAccount,
                          int toAccount,
                          double amount) {
        this.bankService = bankService;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
    }

    @Override
    public void run() {
        try {
            bankService.transfer(fromAccount, toAccount, amount);

            System.out.println(Thread.currentThread().getName()
                    + " Transfer Successful");

        } catch (InvalidAmountException |
                 InsufficientBalanceException e) {

            System.out.println(e.getMessage());
        }
    }
}