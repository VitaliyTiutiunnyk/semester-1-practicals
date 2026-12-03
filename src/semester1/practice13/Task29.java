package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task29 {
    public static void run(){
        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Wood", 5);
        inventory.put("Iron", 3);
        inventory.put("Coal", 2);

        HashMap<String, Integer> swordRecipe = new HashMap<>();
        swordRecipe.put("Iron", 2);
        swordRecipe.put("Wood", 1);

        System.out.println("Інвентар до крафту: " + inventory);

        boolean firstCraft = craftItem(inventory, swordRecipe);
        System.out.println("Перший меч: " + (firstCraft ? "скрафчено" : "не вистачає ресурсів"));
        System.out.println("Інвентар після першого меча: " + inventory);

        boolean secondCraft = craftItem(inventory, swordRecipe);
        System.out.println("Другий меч: " + (secondCraft ? "скрафчено" : "не вистачає ресурсів"));
        System.out.println("Інвентар після другої спроби: " + inventory);
    }

    public static boolean craftItem(HashMap<String, Integer> inv,
                                    HashMap<String, Integer> recipe) {
        for (Map.Entry<String, Integer> entry : recipe.entrySet()) {
            if (inv.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false;
            }
        }

        for (Map.Entry<String, Integer> entry : recipe.entrySet()) {
            inv.put(entry.getKey(), inv.get(entry.getKey()) - entry.getValue());
        }

        Iterator<Map.Entry<String, Integer>> iterator = inv.entrySet().iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getValue() == 0) {
                iterator.remove();
            }
        }
        return true;
    }
}
