package semester1.practice11;

import java.util.Arrays;

public class Task11 {
    public static void run(){
        Object[] oldData = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        growArrayManually(oldData);
        insertElement();

    }
    public static Object[] growArrayManually(Object[] oldData){
        Object[] newData = new Object[15];
        System.arraycopy(oldData, 0, newData, 0, oldData.length);
        newData[10] = 11;
        System.out.println("Масив до розширення: " + Arrays.toString(oldData));
        System.out.println("Масив після розширення до 15 комірок: " + Arrays.toString(newData));
        return newData;
    }
    public static void insertElement() {
        Object[] oldData = {1, 2, 3, 4, 5, 6};
        Object[] newData = new Object[7];

        System.arraycopy(oldData, 0, newData, 0, 2);
        System.arraycopy(oldData, 2, newData, 3, oldData.length - 2);

        newData[2] = 99;

        System.out.println("Масив після вставки 99 на індекс 2: " + Arrays.toString(newData));
    }
}
