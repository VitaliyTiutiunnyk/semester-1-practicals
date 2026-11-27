package semester1.practice12;

import java.util.HashSet;
import java.util.Set;

public class Task01 {
    public static void run(){
        Set<String> langs = new HashSet<>();

        System.out.println(langs.add("Java"));
        System.out.println(langs.add("Python"));
        System.out.println(langs.add("C++"));
        System.out.println(langs.add("Java"));
        System.out.println(langs.size());
        System.out.println(langs.contains("Java"));
        System.out.println(langs.contains("Rust"));
        System.out.println(langs.remove("C++"));
        System.out.println(langs);

    }
}
