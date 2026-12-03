package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task05 {
    public static void run(){
        HashMap<String, String> credentials = new HashMap<>(Map.of(
                "Leyla", "123",
                "Miya", "231",
                "Nastya", "312",
                "Pusick", "132"

        ));
        System.out.println(STR."""
\{login(credentials, "Nastya", "312")}
\{login(credentials, "Lol", "21312")}
\{login(credentials, "Miya", "321")}""");

    }
    public static String login(HashMap<String, String> db, String user, String pass){
        if (!db.containsKey(user)) return "Користувача не знайдено";
        if (db.get(user).equals(pass)) return "Вхід успішний";
        return "Невірний пароль";
    }
}
