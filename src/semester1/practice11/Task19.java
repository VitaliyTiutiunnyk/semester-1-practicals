package semester1.practice11;

import java.util.ArrayList;

public class Task19 {
    public static void run() {
        ArrayList<String> cart = new ArrayList<>();
        System.out.println("На початку кошик порожній: " + cart.isEmpty()
                + ", кількість товарів: " + cart.size());

        cart.add("Хліб");
        cart.add("Молоко");
        cart.add("Кава");
        cart.add("Сир");
        System.out.println("Після додавання чотирьох товарів кошик порожній: " + cart.isEmpty()
                + ", кількість товарів: " + cart.size());
        System.out.println("Вміст кошика: " + cart);

        cart.clear();
        System.out.println("Після оформлення замовлення кошик порожній: " + cart.isEmpty()
                + ", кількість товарів: " + cart.size());
    }
}
