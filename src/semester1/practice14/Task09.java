package semester1.practice14;

import java.util.EnumMap;
import java.util.Map;

public class Task09 {
    enum OrderStatus {
        NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED
    }
    public static void run(){ EnumMap<OrderStatus, Integer> statusStats = new EnumMap<>(OrderStatus.class);
        for (OrderStatus status : OrderStatus.values()) {
            statusStats.put(status, 0);
        }
        OrderStatus[] orders = {
                OrderStatus.NEW,
                OrderStatus.PROCESSING,
                OrderStatus.NEW,
                OrderStatus.SHIPPED,
                OrderStatus.DELIVERED,
                OrderStatus.NEW,
                OrderStatus.CANCELLED,
                OrderStatus.SHIPPED,
                OrderStatus.PROCESSING,
                OrderStatus.DELIVERED
        };
        updateStats(statusStats, orders);
        for (Map.Entry<OrderStatus, Integer> entry : statusStats.entrySet()) {
            System.out.println(entry.getKey() + " — " + entry.getValue());
        }
    }
    public static void updateStats(EnumMap<OrderStatus, Integer> stats, OrderStatus[] orders) {
        for (OrderStatus order : orders) {
            stats.put(order, stats.get(order) + 1);
        }
    }
}
