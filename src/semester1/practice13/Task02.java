package semester1.practice13;

import java.util.HashMap;

public class Task02 {
    public static void run(){
        HashMap<String, Double> currencyRates = new HashMap<>();
        currencyRates.put("USD", 41.2);
        currencyRates.put("EUR", 44.8);
        currencyRates.put("GBP", 52.1);
        System.out.println("Сума в гривнях: "+convertToUah(currencyRates, "USD", 10000));
        System.out.println( currencyRates.getOrDefault("PLN", 0.0));
        System.out.println(currencyRates.containsValue(44.8));
    }
    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount){
        if (!rates.containsKey(currency)){
            System.out.println("Валюта не підтримується!!!");
            return 0;
        }
        return  amount * rates.get(currency);
    }
}
