package semester1.practice12;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task11 {
    public static void run(){
        Set<String> userPermissions = new HashSet<>(List.of("READ", "WRITE", "EXPORT"));
        Set<String> requiredPermissions = new HashSet<>(List.of("READ", "WRITE", "DELETE"));
        System.out.println("Повний доступ: " +
                hasAccess(userPermissions, requiredPermissions));

        System.out.println("Не вистачає: " +
                getMissingPermissions(userPermissions, requiredPermissions));

        Set<String> emptyRequirements = new HashSet<>();

        System.out.println("Порожні вимоги: " +
                hasAccess(userPermissions, emptyRequirements));

    }
    public static   boolean  hasAccess(Set<String> userPerms, Set<String> requiredPerms){
        return userPerms.containsAll(requiredPerms);
    }
    public static Set<String> getMissingPermissions(Set<String> userPerms, Set<String> requiredPerms){
        Set<String> missing = new HashSet<>(requiredPerms);
        missing.removeAll(userPerms);
        return missing;
    }
}
