package semester1.practice14;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;

public class Task10 {
    public static void run(){
        EnumMap<DayOfWeek, ArrayList<String>> schedule = new EnumMap<>(DayOfWeek.class);
        schedule.computeIfAbsent(DayOfWeek.FRIDAY, d -> new ArrayList<>()).add("Java");
        schedule.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Математика");
        schedule.computeIfAbsent(DayOfWeek.WEDNESDAY, d -> new ArrayList<>()).add("Бази даних");
        schedule.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Англійська");
        for (Map.Entry<DayOfWeek, ArrayList<String>> entry : schedule.entrySet()) {
            System.out.println(entry.getKey() + " — " + entry.getValue());
        }
    }
}
