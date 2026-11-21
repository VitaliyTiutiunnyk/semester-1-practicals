package semester1.practice11;

public class Task05 {
    public static void testIntegerPool(){
        Integer a = 100;
        Integer b = 100;
        System.out.println("Порівняння 100 через ==: " + (a == b));
        System.out.println("Порівняння 100 через equals: " + a.equals(b));
        Integer x = 250;
        Integer y = 250;
        System.out.println("Порівняння 250 через ==: " + (x == y));
        System.out.println("Порівняння 250 через equals: " + x.equals(y));

    }
}
