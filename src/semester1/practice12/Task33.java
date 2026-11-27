package semester1.practice12;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Task33 {
    public static void run(){
        Set<String> alex = new LinkedHashSet<>(List.of("Maria", "Bohdan", "Olena"));
        Set<String> maria = new LinkedHashSet<>(List.of("Alex", "Bohdan", "Ihor", "Sofia"));
        Set<String> bohdan = new LinkedHashSet<>(List.of("Alex", "Maria", "Olena", "Taras"));
        Set<String> olena = new LinkedHashSet<>(List.of("Alex", "Bohdan", "Sofia"));

        System.out.println("Друзі Alex: " + alex);
        System.out.println("Друзі Maria: " + maria);
        System.out.println("Друзі Bohdan: " + bohdan);
        System.out.println("Друзі Olena: " + olena);

        System.out.println("\nСпільні друзі Alex і Maria: " + mutualFriends(alex, maria));
        System.out.println("Спільні друзі Alex і Bohdan: " + mutualFriends(alex, bohdan));

        Set<String> friendsOfFriends = new LinkedHashSet<>();
        friendsOfFriends.addAll(maria);
        friendsOfFriends.addAll(bohdan);
        friendsOfFriends.addAll(olena);
        System.out.println("\nМожливо, ви знайомі (рекомендації для Alex): "
                + suggestedFriends("Alex", alex, friendsOfFriends));

        System.out.println("\nЗагальна кількість унікальних людей у мережі: "
                + uniqueNetworkSize(List.of(alex, maria, bohdan, olena)));
    }

    static Set<String> mutualFriends(Set<String> u1, Set<String> u2) {
        Set<String> result = new LinkedHashSet<>(u1);
        result.retainAll(u2);
        return result;
    }

    static Set<String> suggestedFriends(String user, Set<String> myFriends,
                                        Set<String> friendOfFriendSet) {
        Set<String> result = new LinkedHashSet<>(friendOfFriendSet);
        result.removeAll(myFriends);
        result.remove(user);
        return result;
    }

    static int uniqueNetworkSize(List<Set<String>> allGroups) {
        Set<String> union = new LinkedHashSet<>();
        for (Set<String> group : allGroups) {
            union.addAll(group);
        }
        return union.size();
    }
}
