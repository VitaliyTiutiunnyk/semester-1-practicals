package semester1.practice11;

import java.util.ArrayList;
import java.util.Arrays;

public class Task09 {
    public static void run(){
        String[] fixedArray = new String[3];
        fixedArray[0] = "A";
        fixedArray[1] = "B";
        fixedArray[2] = "C";
        try {
            fixedArray[3] = "...";
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Помилка: вихід за межі масиву!");
        }
        ArrayList<String> dynamicList = new ArrayList<>(Arrays.asList("15", "20", "40"));
        dynamicList.add("another");
        dynamicList.add("another one");
        dynamicList.add(1, "...");
        dynamicList.remove(0);
        System.out.println("Масив фіксованої довжини: "+Arrays.toString(fixedArray));
        System.out.println("Динамічний ArrayList: "+ dynamicList);


    }
}
