package semester1.practice12;
import java.util.*;
public class Task21 {
    public static void run(){
        List<String> commands = new ArrayList<>(List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP"));
        ListIterator<String> it = commands.listIterator();
        while (it.hasNext()){
            String command = it.next();
            if (command.equals("ERROR_TEMP")) {
                it.set("RETRY");
            }
            if (command.equals("LOAD")){
                it.add("VALIDATE");
            }
        }
        System.out.println(commands);
    }
}
