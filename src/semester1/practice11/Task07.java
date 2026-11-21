package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task07 {
    public static void run(){
        double d = Double.parseDouble("36.6");
        Double value = Double.valueOf("99.95");
        System.out.println("Double.parseDouble(\"36.6\") повернув: " + d);
        System.out.println("Double.valueOf(\"99.95\") повернув: " + value);
        double a = 0.0 / 0.0;
        double b = 1.0 / 0.0;
        System.out.println("Чи є результат 0.0 / 0.0 NaN: " + Double.isNaN(a));
        System.out.println("Чи є результат 1.0 / 0.0 нескінченністю: " + Double.isInfinite(b));
        System.out.println("Цифри, знайдені в тексті: " + extractDigitsFromText("Server-04: CPU 85%, RAM 16GB"));
    }

    public static List<Integer> extractDigitsFromText(String text){
        ArrayList<Integer> digits = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isDigit(ch)) {
                digits.add(Character.getNumericValue(ch));
            }

        }
        return digits;
    }
}
