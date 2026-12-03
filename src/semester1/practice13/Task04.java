package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task04 {
    public static void run(){
        HashMap<String, String> dict = new HashMap<>(Map.of(
                "apple","яблуко",
                "book", "книга",
                "list", "список",
                "knowledge","знання",
                "stream","потік",
                "fight", "стичка"
        ));
        System.out.println(translate(dict, "Apple"));
        System.out.println(translate(dict, " BOOK "));
        System.out.println(translate(dict,"unknown"));
        System.out.println(translate(dict, null));
    }
    public static String translate(HashMap<String, String> dict, String word){
        if (word==null) return "Невідомо";
        String normalized =  word.trim().toLowerCase();
       return dict.getOrDefault(normalized, "Переклад не знайдено");
    }
}
