package semester1.practice13;

import java.util.HashMap;

public class Task01 {
    public static void run(){
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег","0964312712");
        phoneBook.put("Анна", "0973214563");
        phoneBook.put("Максим","0931224512");
        phoneBook.put("Ірина","0678453213");
        System.out.println(phoneBook.get("Анна"));
        System.out.println(phoneBook.get("Тарас"));
        phoneBook.put("Олег", "0964231332");
        phoneBook.remove("Максим");
        System.out.println("Розмір: "+phoneBook.size());
        System.out.println(phoneBook);
    }
}
