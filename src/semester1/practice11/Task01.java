package semester1.practice11;

import java.util.ArrayList;

public class Task01 {
    public static void demonstrateWrapperTwins(){
        Byte objByte = (byte) 10;
        Short objShort = (short) 15;
        Integer objInt = 20;
        Long objLong = (long) 100;
        Float objFloat = (float) 3.14;
        Double objDouble = 5.55;
        Character objChar = 'A';
        Boolean objBoolean = Boolean.TRUE;
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        System.out.println("Значення " + objByte + " має тип " + objByte.getClass().getSimpleName());
        System.out.println("Значення " + objShort + " має тип " + objShort.getClass().getSimpleName());
        System.out.println("Значення " + objInt + " має тип " + objInt.getClass().getSimpleName());
        System.out.println("Значення " + objLong + " має тип " + objLong.getClass().getSimpleName());
        System.out.println("Значення " + objFloat + " має тип " + objFloat.getClass().getSimpleName());
        System.out.println("Значення " + objDouble + " має тип " + objDouble.getClass().getSimpleName());
        System.out.println("Значення " + objChar + " має тип " + objChar.getClass().getSimpleName());
        System.out.println("Значення " + objBoolean + " має тип " + objBoolean.getClass().getSimpleName());

        System.out.println("Список чисел у ArrayList: " + numbers);
    }

    }
