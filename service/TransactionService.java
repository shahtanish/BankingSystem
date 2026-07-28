package service;

import model.Transaction;

import java.util.ArrayList;

public class TransactionService {

    private ArrayList<Transaction> history = new ArrayList<>();

    public void add(Transaction transaction) {

        history.add(transaction);

    }

    public void showHistory() {

        System.out.println("\n========== HISTORY ==========");

        if(history.isEmpty()){

            System.out.println("No Transactions Found");
            return;

        }

        for(Transaction t : history){

            System.out.println(t);

        }

    }

}