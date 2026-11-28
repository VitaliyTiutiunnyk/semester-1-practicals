package semester1.practice12.homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class Task2PaymentFilterAndAudit {
    public static void main(String[] args) {
        HashSet<String> blockedShops = new HashSet<>(List.of("ScamShop", "FakeStore"));
        double maxLimit = 20000.0;
        PaymentProcessor processor = new PaymentProcessor(blockedShops, maxLimit);

        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new TransferPayment("P-02", "Comfy", 10000.0));
        processor.addPayment(new CardPayment("P-03", "ScamShop", 5000.0));
        processor.addPayment(new TransferPayment("P-04", "LuxWatch", 25000.0));
        processor.addPayment(new CardPayment("P-05", "Rozetka", 2000.0));
        processor.addPayment(new TransferPayment("P-06", "Allo", 5000.0));

        System.out.println("================ 🛡️ БАНКІВСЬКИЙ ПЛАТІЖНИЙ ФІЛЬТР 🛡️ ================");
        System.out.println("Чорний список магазинів [" + processor.getBlockedShopsCopy().size() + "]: "
                + processor.getBlockedShopsCopy());
        System.out.println("Ліміт одного платежу: " + money(maxLimit)
                + " грн | Вхідних платежів: " + processor.getPaymentsCopy().size());

        System.out.println();
        System.out.println("--- Очищення черги через Iterator.remove() ---");
        int removed = processor.cleanPayments();

        System.out.println();
        System.out.println("--- Схвалені платежі (залишилось "
                + processor.getPaymentsCopy().size() + ") ---");
        for (Payment payment : processor.getPaymentsCopy()) {
            System.out.println("  ✅ " + payment.getId() + " | "
                    + String.format(Locale.US, "%-7s", payment.getShopName())
                    + " | Сума: " + String.format(Locale.US, "%8.2f", payment.getAmount())
                    + " | Комісія: " + String.format(Locale.US, "%6.2f", payment.calculateFee())
                    + " | Нетто: " + String.format(Locale.US, "%8.2f", payment.getNetAmount())
                    + " грн");
        }

        double gross = processor.getTotalGross();
        double fees = processor.getTotalFees();

        System.out.println();
        System.out.println("--- Фінансовий підсумок ---");
        System.out.println("Видалено платежів: " + removed
                + " | Схвалено: " + processor.getPaymentsCopy().size());
        System.out.println("Загальна сума (брутто): " + money(gross) + " грн");
        System.out.println("Загальна комісія:       " + money(fees) + " грн");
        System.out.println("Чиста сума (нетто):     " + money(gross - fees) + " грн");
        System.out.println("Унікальні магазини [" + processor.getApprovedShops().size() + "]: "
                + processor.getApprovedShops());
        System.out.println("====================================================================");
    }

    private static String money(double amount) {
        return String.format(Locale.US, "%.2f", amount);
    }
}

abstract class Payment {
    private final String id;
    private final String shopName;
    private final double amount;

    Payment(String id, String shopName, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума платежу має бути більшою за нуль: " + amount);
        }
        this.id = id;
        this.shopName = shopName;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public String getShopName() {
        return shopName;
    }

    public double getAmount() {
        return amount;
    }

    public abstract double calculateFee();

    public double getNetAmount() {
        return amount - calculateFee();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Payment other = (Payment) obj;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return id + " | " + shopName + " | " + amount + " грн";
    }
}

class CardPayment extends Payment {
    CardPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.015;
    }
}

class TransferPayment extends Payment {
    TransferPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.02 + 20.0;
    }
}

class PaymentProcessor {
    private ArrayList<Payment> payments = new ArrayList<>();
    private HashSet<String> blockedShops;
    private double maxLimit;

    PaymentProcessor(HashSet<String> blockedShops, double maxLimit) {
        this.blockedShops = new HashSet<>(blockedShops);
        this.maxLimit = maxLimit;
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    public HashSet<String> getBlockedShopsCopy() {
        return new HashSet<>(blockedShops);
    }

    public ArrayList<Payment> getPaymentsCopy() {
        return new ArrayList<>(payments);
    }

    public int cleanPayments() {
        int removed = 0;
        HashSet<String> seenIds = new HashSet<>();
        Iterator<Payment> iterator = payments.iterator();

        while (iterator.hasNext()) {
            Payment payment = iterator.next();
            if (!seenIds.add(payment.getId())) {
                printRemoved("[ДУБЛІКАТ]", payment);
                iterator.remove();
                removed++;
            } else if (blockedShops.contains(payment.getShopName())) {
                printRemoved("[ЧОРНИЙ СПИСОК]", payment);
                iterator.remove();
                removed++;
            } else if (payment.getAmount() > maxLimit) {
                printRemoved("[ПОНАД ЛІМІТ]", payment);
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalGross() {
        double total = 0;
        for (Payment payment : payments) {
            total += payment.getAmount();
        }
        return total;
    }

    public double getTotalFees() {
        double total = 0;
        for (Payment payment : payments) {
            total += payment.calculateFee();
        }
        return total;
    }

    public HashSet<String> getApprovedShops() {
        HashSet<String> shops = new HashSet<>();
        for (Payment payment : payments) {
            shops.add(payment.getShopName());
        }
        return shops;
    }

    private void printRemoved(String reason, Payment payment) {
        System.out.println("  ❌ " + String.format(Locale.US, "%-16s", reason)
                + payment.getId() + " | " + payment.getShopName() + " ("
                + String.format(Locale.US, "%.2f", payment.getAmount()) + " грн) — видалено!");
    }
}
