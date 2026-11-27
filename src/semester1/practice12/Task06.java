package semester1.practice12;

import java.util.*;

public class Task06 {
    public static void run(){
        HashSet<String> text = new HashSet<String>();
        text.add("lol");
        text.add(null);
        LinkedHashSet<String> text1 = new LinkedHashSet<>(text);
        text1.add(null);
        System.out.println();
        System.out.println(text);
        System.out.println(text1);
        System.out.println("Линкед після другого нула: "+text1);
        System.out.println(text1.size());
        try {
            TreeSet<String> text2 = new TreeSet<>(text1);
        }catch (NullPointerException e){
            System.out.println("Неможливо передати нулл");
        }
        Set<String> activeCodes = new HashSet<>();
        System.out.println(registerPromoCode(activeCodes, "java2026"));
        System.out.println(registerPromoCode(activeCodes, "JAVA2026"));
        System.out.println(registerPromoCode(activeCodes, ""));
        System.out.println(registerPromoCode(activeCodes, null));
        System.out.println(activeCodes);
    }
    public static boolean registerPromoCode(Set<String> activeCodes, String code){
        if (code == null || code.isEmpty()) {
            return false;
        }
        code = code.toUpperCase();
        return activeCodes.add(code);
    }
}
