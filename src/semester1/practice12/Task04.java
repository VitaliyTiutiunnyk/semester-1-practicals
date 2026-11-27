package semester1.practice12;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task04 {
    public static void run(){
        List<String> receiptIds = List.of(
                "R101", "R102", "R103", "R104", "R102", "R105"
        );

        List<String> uniqueIds = List.of(
                "R201", "R202", "R203", "R204", "R205"
        );

        System.out.println("Список з дублікатами: " + findFirstDuplicate(receiptIds));
        System.out.println("Унікальний список: " + findFirstDuplicate(uniqueIds));

    }
    public static  String findFirstDuplicate(List<String> ids){
        Set<String> seen = new HashSet<String>();
        for (String id : ids) {
            if (!seen.add(id)) {
                return id;
            }
        }
        return null;
    }
}
