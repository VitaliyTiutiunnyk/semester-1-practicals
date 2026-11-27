package semester1.practice12;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task10 {
    public static void run(){
        Set<String> skillsNeed = new HashSet<>(List.of("Java", "SQL", "Git", "Docker", "Spring", "Python"));
        Set<String> person1 =new HashSet<>(List.of("Java", "Python", "Git"));
        Set<String> person2 = new HashSet<>(List.of("Docker", "Spring", "Python"));
        Set<String> person3 = new HashSet<>(List.of("Java", "SQL", "Git", "Docker", "Spring", "Python"));
        checkCandidate(skillsNeed, person1, "Кандидат 1");
        checkCandidate(skillsNeed, person2, "Кандидат 1");
        checkCandidate(skillsNeed, person3, "Кандидат 1");
    }
    public static void checkCandidate(Set<String> vacancy, Set<String> candidate, String name){
        Set<String> common = SetMathUtils.intersection(vacancy, candidate);
        Set<String> all = SetMathUtils.union(vacancy, candidate);
        Set<String> missing = SetMathUtils.difference(vacancy, candidate);
        double jaccard = (double) common.size() / all.size() * 100;
        System.out.println("\n" + name);
        System.out.println("Коефіцієнт Жаккара: " + jaccard + "%");
        System.out.println("Не вистачає навичок: " + missing);
    }

}
