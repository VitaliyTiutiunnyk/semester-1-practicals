package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task03 {
    public static List<Integer>  parseNumbersFromStrings(String[] inputs){
        ArrayList<Integer> numbers = new ArrayList<>();
        int sum = 0;
        for (String str : inputs) {
            try {
                int number = Integer.parseInt(str);
                sum += number;
                Integer value = Integer.valueOf(str);
                numbers.add(value);
            }catch (NumberFormatException e){
                System.out.println("Не вдалося перетворити рядок \"" + str + "\" у число");
            }
        }
        System.out.println("Сума всіх коректних чисел: " + sum);
        System.out.println("Список отриманих чисел: "+ numbers);
        return numbers;
    }
}
