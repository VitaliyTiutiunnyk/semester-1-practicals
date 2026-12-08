package semester1.practice14;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class Task36 {
    public static void run(){
        LinkedHashMap<String, Integer> sessions = new LinkedHashMap<>();
        sessions.put("token1", 5);
        sessions.put("token2", 45);
        sessions.put("token3", 10);
        sessions.put("token4", 60);
        sessions.put("token5", 20);
        sessions.put("token6", 35);
        try {
            for (String token : sessions.keySet()) {
                if (sessions.get(token) > 30) {
                    sessions.remove(token);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Помилка видалення під час for each");
        }
        Iterator<Map.Entry<String, Integer>> it = sessions.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() > 30) {
                it.remove();
            }
        }
        System.out.println("Активні сесії: " + sessions);
    }
}
