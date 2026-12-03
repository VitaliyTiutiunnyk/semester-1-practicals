package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Task25 {
    public static void run(){
        HashMap<String, ArrayList<String>> groups = new HashMap<>();

        addStudentToGroup(groups, "КН-11", "Олександр");
        addStudentToGroup(groups, "КН-11", "Марія");
        addStudentToGroup(groups, "КН-12", "Богдан");
        addStudentToGroup(groups, "КН-12", "Софія");
        addStudentToGroup(groups, "ІПЗ-11", "Олена");
        addStudentToGroup(groups, "ІПЗ-11", "Тарас");

        for (Map.Entry<String, ArrayList<String>> entry : groups.entrySet()) {
            System.out.println("Група " + entry.getKey() + ": " + entry.getValue()
                    + " | кількість студентів: " + entry.getValue().size());
        }
    }

    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups,
                                         String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
        groups.get(groupName).add(studentName);
    }
}
