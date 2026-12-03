package semester1.practice13;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Task26 {
    public static void run(){
        HashMap<String, HashSet<String>> eventVisitors = new HashMap<>();

        registerVisitor(eventVisitors, "Java Meetup", "Олександр");
        registerVisitor(eventVisitors, "Java Meetup", "Марія");
        registerVisitor(eventVisitors, "Java Meetup", "Олександр");
        registerVisitor(eventVisitors, "Hackathon", "Марія");
        registerVisitor(eventVisitors, "Hackathon", "Богдан");
        registerVisitor(eventVisitors, "Hackathon", "Марія");

        for (Map.Entry<String, HashSet<String>> entry : eventVisitors.entrySet()) {
            System.out.println("Подія " + entry.getKey() + ": " + entry.getValue()
                    + " | унікальних відвідувачів: " + entry.getValue().size());
        }

        HashSet<String> common = new HashSet<>(eventVisitors.get("Java Meetup"));
        common.retainAll(eventVisitors.get("Hackathon"));
        System.out.println("Спільні відвідувачі обох подій: " + common);
    }

    public static void registerVisitor(HashMap<String, HashSet<String>> map,
                                       String event, String visitor) {
        if (!map.containsKey(event)) {
            map.put(event, new HashSet<>());
        }
        map.get(event).add(visitor);
    }
}
