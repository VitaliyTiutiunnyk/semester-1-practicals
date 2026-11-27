package semester1.practice12;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Task38 {
    public static void run(){
        Set<String> binancePairs =
                new LinkedHashSet<>(List.of("BTC/USDT", "ETH/USDT", "SOL/USDT", "BNB/USDT"));
        Set<String> krakenPairs =
                new LinkedHashSet<>(List.of("ETH/USDT", "SOL/USDT", "DOT/USDT", "ADA/USDT"));

        Set<String> arbitragePairs = new LinkedHashSet<>(binancePairs);
        arbitragePairs.retainAll(krakenPairs);

        Set<String> allPairs = new LinkedHashSet<>(binancePairs);
        allPairs.addAll(krakenPairs);
        Set<String> exclusivePairs = new LinkedHashSet<>(allPairs);
        exclusivePairs.removeAll(arbitragePairs);

        System.out.println("Пари на Binance: " + binancePairs);
        System.out.println("Пари на Kraken: " + krakenPairs);
        System.out.println("Спільні пари для арбітражу: " + arbitragePairs);
        System.out.println("Ексклюзивні пари кожної біржі: " + exclusivePairs);

        List<TradeOrder> orders = new ArrayList<>(List.of(
                new TradeOrder("o-1", "BTC/USDT", 60000, 0.5),
                new TradeOrder("o-2", "ETH/USDT", 3000, 2.0),
                new TradeOrder("o-3", "DOT/USDT", 7, 100),
                new TradeOrder("o-4", "SOL/USDT", 150, 10),
                new TradeOrder("o-5", "ETH/USDT", 3000, 0),
                new TradeOrder("o-6", "ADA/USDT", 0.5, 1000),
                new TradeOrder("o-7", "BTC/USDT", 60000, 0.2)
        ));

        System.out.println("\nОрдерів до перевірки: " + orders.size());

        int removed = 0;
        Iterator<TradeOrder> iterator = orders.iterator();
        while (iterator.hasNext()) {
            TradeOrder order = iterator.next();
            if (!arbitragePairs.contains(order.getPair()) || order.getVolume() <= 0) {
                System.out.println("  Відхилено ордер " + order.getOrderId()
                        + " (пара: " + order.getPair() + ", об'єм: " + order.getVolume() + ")");
                iterator.remove();
                removed++;
            }
        }

        System.out.println("\nВідхилено ордерів без арбітражної пари або з нульовим об'ємом: " + removed);

        double liquidity = 0;
        for (TradeOrder order : orders) {
            liquidity += order.getPrice() * order.getVolume();
        }
        System.out.println("Ордери, що залишились: " + orders);
        System.out.println("Сумарна ліквідність: " + liquidity + " USDT");
    }
}

final class TradeOrder {
    private final String orderId;
    private final String pair;
    private final double price;
    private final double volume;

    TradeOrder(String orderId, String pair, double price, double volume) {
        this.orderId = orderId;
        this.pair = pair;
        this.price = price;
        this.volume = volume;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getPair() {
        return pair;
    }

    public double getPrice() {
        return price;
    }

    public double getVolume() {
        return volume;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TradeOrder other = (TradeOrder) obj;
        return Objects.equals(orderId, other.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(orderId);
    }

    @Override
    public String toString() {
        return orderId + " " + pair + " | ціна: " + price
                + ", об'єм: " + volume;
    }
}
