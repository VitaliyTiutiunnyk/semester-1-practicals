
package semester1.practice13;

import java.util.HashMap;

public class Task14 {
    public static void run(){
        System.out.println(areAnagrams("listen", "silent"));
        System.out.println(areAnagrams("Java", "avaj"));
        System.out.println(areAnagrams("hello", "world"));

    }
    public static HashMap<Character, Integer> countChars(String text){
        HashMap<Character, Integer> map =new HashMap<>();
        text=text.toLowerCase();
        for (char c :text.toCharArray()){
            if (c!=' '){
                map.put(c, map.getOrDefault(c,0)+1);
            }
        }
        return map;
    }
    public static boolean areAnagrams(String a, String b){
        return countChars(a).equals(countChars(b));
    }
}
