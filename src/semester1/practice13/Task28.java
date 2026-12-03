package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task28 {
    public static void run(){
        ArrayList<Transaction> transactions = new ArrayList<>(List.of(
                new Transaction("Олена", 5000),
                new Transaction("Богдан", 1200),
                new Transaction("Олена", -1500),
                new Transaction("Марія", 800),
                new Transaction("Богдан", -400),
                new Transaction("Олена", 250),
                new Transaction("Марія", -300),
                new Transaction("Богдан", 2000)
        ));

        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();

        for (Transaction transaction : transactions) {
            finalBalances.put(transaction.getClient(),
                    finalBalances.getOrDefault(transaction.getClient(), 0.0)
                            + transaction.getAmount());
            txCounts.put(transaction.getClient(),
                    txCounts.getOrDefault(transaction.getClient(), 0) + 1);
        }

        System.out.println("Звіт по клієнтах:");
        String richestClient = null;
        double maxBalance = Double.MIN_VALUE;

        for (Map.Entry<String, Double> entry : finalBalances.entrySet()) {
            System.out.println("  " + entry.getKey() + ": баланс " + entry.getValue()
                    + " грн | операцій: " + txCounts.get(entry.getKey()));
            if (entry.getValue() > maxBalance) {
                maxBalance = entry.getValue();
                richestClient = entry.getKey();
            }
        }

        System.out.println("Найбільший баланс у клієнта: " + richestClient
                + " (" + maxBalance + " грн)");
    }
}

class Transaction {
    private String client;
    private double amount;

    Transaction(String client, double amount) {
        this.client = client;
        this.amount = amount;
    }

    public String getClient() {
        return client;
    }

    public double getAmount() {
        return amount;
    }
}
