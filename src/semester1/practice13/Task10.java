package semester1.practice13;

import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task10 {
    public static void run(){
        HashMap<String, Integer> stock = new HashMap<>(Map.of(
                "Монітор", 3100,
                "Миша", 950,
                "Клавіатура", 1350,
                "Коврик", 0,
                "Навушники", 1700,
                "Мікрофон", 0
        ));
        try {
            // Спроба видалення елементів через foreach викликає ConcurrentModificationException.
            // Після першого видалення ітератор виявляє зміну HashMap,
            // тому цикл переривається, а частина елементів залишається.
            for (String k : stock.keySet()){
                stock.remove(k);
            }
        }  catch (ConcurrentModificationException e){
            System.out.println("Помилка видалення всередині foreach");
        }
        stock.entrySet().removeIf(stringIntegerEntry -> stringIntegerEntry.getValue() <= 0);
        // Після невдалої спроби видалення через foreach
        // деякі елементи могли бути видалені ще до виникнення помилки.
        System.out.println(stock);
    }
}
