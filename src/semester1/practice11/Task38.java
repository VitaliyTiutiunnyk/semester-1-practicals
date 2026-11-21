package semester1.practice11;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Task38 {
    public static void run() {
        List<String> receiptLines = List.of(
                "Хліб: 35", "Молоко: 48", "Помилка сканера: N/A",
                "Кава: 240", "Пакет: 5", "Сир: 185");

        var prices = new ArrayList<Integer>();
        for (String line : receiptLines) {
            int colon = line.lastIndexOf(':');
            String value = line.substring(colon + 1).trim();
            try {
                prices.add(Integer.parseInt(value));
            } catch (NumberFormatException e) {
                System.out.println("Не вдалося розпізнати ціну в рядку: " + line);
            }
        }
        System.out.println("Усі розпізнані ціни: " + prices);

        Iterator<Integer> it = prices.iterator();
        while (it.hasNext()) {
            if (it.next() < 40) {
                it.remove();
            }
        }
        System.out.println("Після видалення покупок дешевших за 40 грн: " + prices);

        int total = 0;
        for (Integer price : prices) {
            total += price;
        }
        System.out.println("Загальна сума до сплати: " + total + " грн");
    }
}
