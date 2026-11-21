package semester1.practice11;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Task32 {
    public static void run() {
        ArrayList<String> logs = new ArrayList<>(List.of(
                "INFO: Start", "DEBUG: Init", "ERROR: Timeout", "DEBUG: Retry", "INFO: Done"));
        System.out.println("Початкові логи: " + logs);

        Iterator<String> it = logs.iterator();
        while (it.hasNext()) {
            if (it.next().startsWith("DEBUG:")) {
                it.remove();
            }
        }
        System.out.println("Після видалення DEBUG-логів: " + logs);

        ListIterator<String> listIt = logs.listIterator();
        while (listIt.hasNext()) {
            String line = listIt.next();
            if (line.contains("ERROR")) {
                listIt.set("CRITICAL ERROR: Timeout");
            }
        }
        System.out.println("Після заміни ERROR на CRITICAL ERROR: " + logs);

        System.out.println("Обхід у зворотному порядку:");
        while (listIt.hasPrevious()) {
            System.out.println("  " + listIt.previous());
        }
    }
}
