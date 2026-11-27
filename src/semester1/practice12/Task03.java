package semester1.practice12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class Task03 {
    public static void run(){
        List<String> rawLogs = new ArrayList<>(Arrays.asList("192.168.1.10", "192.168.1.10","192.168.1.10"
        , "192.168.1.11","192.168.1.12","192.168.1.13","192.168.1.14","192.168.1.15","192.168.1.16","192.168.1.17"));
        List<String> uniqueLogs = deduplicatePreserveOrder(rawLogs);
        System.out.println("Записи до: " + rawLogs.size());
        System.out.println("Записи після: " + uniqueLogs.size());
        System.out.println("Відкинуто дублікатів: " + (rawLogs.size() - uniqueLogs.size()));
        System.out.println("Унікальні IP: " + uniqueLogs);
    }
    public static List<String> deduplicatePreserveOrder(List<String> input){
        LinkedHashSet<String> uniqueLogs = new LinkedHashSet<>(input);
        return new ArrayList<>(uniqueLogs);
    }
}
