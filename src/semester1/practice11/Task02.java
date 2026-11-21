package semester1.practice11;

import java.util.ArrayList;

public class Task02 {
    public static void showCompilerUnderTheHood(){
        int a = 42;
        Integer boxed = a;
        ArrayList<Integer> list = new ArrayList<>();
        list.add(100);
        int unboxed = list.get(0);
        System.out.println("Автоматичне перетворення:");
        System.out.println("Після autoboxing (int -> Integer): " + boxed);
        System.out.println("Після unboxing (Integer -> int): " + unboxed);
        int b = 42;
        Integer boxed2 = Integer.valueOf(b);
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(Integer.valueOf(100));
        int unboxed2 = list2.get(0).intValue();
        System.out.println("\nЯвне перетворення:");
        System.out.println("Після Integer.valueOf(42): " + boxed2);
        System.out.println("Після intValue(): " + unboxed2);
        double number = 3.14;
        Double boxedDouble = Double.valueOf(number);
        double unboxedDouble = boxedDouble.doubleValue();
        System.out.println("\nDouble:");
        System.out.println("Упаковане через Double.valueOf(): " + boxedDouble);
        System.out.println("Розпаковане через doubleValue(): " + unboxedDouble);
        boolean flag = true;
        Boolean boxedBoolean = Boolean.valueOf(flag);
        boolean unboxedBoolean = boxedBoolean.booleanValue();
        System.out.println("\nBoolean:");
        System.out.println("Упаковане через Boolean.valueOf(): " + boxedBoolean);
        System.out.println("Розпаковане через booleanValue(): " + unboxedBoolean);

    }
}
