package semester1.practice14;

import java.util.EnumMap;
import java.util.Map;
import java.util.TreeMap;

public class Task35 {
    enum Department { ENGINEERING, DESIGN, MARKETING }
    public static void run(){
        EnumMap<Department, TreeMap<String, Double>> staff = new EnumMap<>(Department.class);
        for (Department department : Department.values()) {
            staff.put(department, new TreeMap<>());
        }
        staff.get(Department.ENGINEERING).put("Тютюнник", 2500.0);
        staff.get(Department.ENGINEERING).put("Верещака", 3000.0);
        staff.get(Department.DESIGN).put("Палій", 2100.0);
        staff.get(Department.MARKETING).put("Глушан", 1800.0);
        staff.get(Department.MARKETING).put("Єськов", 2200.0);
        double total = 0;
        for (Map.Entry<Department, TreeMap<String, Double>> entry : staff.entrySet()) {
            double sum = 0;
            for (double salary : entry.getValue().values()) {
                sum += salary;
            }
            total += sum;
            System.out.println(entry.getKey() + ": " + entry.getValue() + " | фонд: " + sum);
        }
        System.out.println("Загальний бюджет: " + total);
    }
}
