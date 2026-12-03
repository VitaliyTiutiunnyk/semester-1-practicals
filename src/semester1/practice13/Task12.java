package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Task12 {
    public static void run(){
        HashMap<String, String> countryByCity = new HashMap<>(Map.of(
                "Київ" , "Україна",
                "Львів" , "Україна",
                "Варшава" , "Польща",
                "Краків" ,"Польща",
                "Берлін", "Німеччина"
        ));
        System.out.println(findCitiesByCountry(countryByCity, "Україна"));
        System.out.println(findCitiesByCountry(countryByCity, "Польща"));
    }
    public static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry){
        ArrayList<String> cities = new ArrayList<>();
        for (Map.Entry<String,String> citi: map.entrySet()){;
            if (targetCountry.equals(citi.getValue())) {
                cities.add(citi.getKey());
            }
        }
        return cities;
    }
}
