package semester1.practice11;

public class Task08 {
    public static void run(){
        int binary =Integer.parseInt("101010", 2);
        int hex = Integer.parseInt("FF", 16);
        System.out.println("101010 у десятковій системі: " + binary);
        System.out.println("FF у десятковій системі: " + hex);
       convertNumberSystems(500);

    }
    public static void convertNumberSystems(int number){
        System.out.println("Двійкова: " + Integer.toBinaryString(number));
        System.out.println("Вісімкова: " + Integer.toOctalString(number));
        System.out.println("Шістнадцяткова: " + Integer.toHexString(number));

    }
}
