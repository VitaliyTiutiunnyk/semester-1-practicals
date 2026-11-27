package semester1.practice12;

import java.util.List;
import java.util.TreeSet;

public class Task05 {
    public static void run(){
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String cleanText = text.replaceAll("[^a-zA-Z\\s]", "").toLowerCase();
        String[] words = cleanText.split("\\s+");
        TreeSet<String> uniqueWords = new TreeSet<>(List.of(words));
        System.out.println("Загальна кількість слів: " + words.length);
        System.out.println("Кількість унікальних слів: " + uniqueWords.size());
        System.out.println("Перше слово: " + uniqueWords.first());
        System.out.println("Останнє слово: " + uniqueWords.last());
        double diversity = (double) uniqueWords.size() / words.length * 100;
        System.out.printf("Лексичне різноманіття: %.2f%%", diversity);
    }
}
