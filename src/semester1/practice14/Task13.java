package semester1.practice14;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Properties;
import java.util.WeakHashMap;

public class Task13 {
    public static void run(){
        Properties properties = new Properties();
        properties.setProperty("db.host", "localhost");
        properties.setProperty("db.port", "5432");
        properties.setProperty("app.mode", "dev");
        System.out.println("db.host: " + properties.getProperty("db.host"));
        System.out.println("db.user: " + properties.getProperty("db.user", "root"));

        HashMap<String, Integer> hashMap = new HashMap<>();
        hashMap.put(new String("KEY"), 1);
        hashMap.put(new String("KEY"), 2);
        System.out.println("HashMap розмір: " + hashMap.size());

        IdentityHashMap<String, Integer> identityHashMap = new IdentityHashMap<>();
        identityHashMap.put(new String("KEY"), 1);
        identityHashMap.put(new String("KEY"), 2);
        System.out.println("IdentityHashMap розмір: " + identityHashMap.size());

        WeakHashMap<String, String> weakHashMap = new WeakHashMap<>();
        String strongKey = new String("temp");
        weakHashMap.put(strongKey, "value");
        System.out.println("WeakHashMap до GC: " + weakHashMap.size());
        strongKey = null;
        System.gc();
        System.out.println("WeakHashMap після GC: " + weakHashMap.size());
    }
}
