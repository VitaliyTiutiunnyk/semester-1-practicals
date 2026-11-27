package semester1.practice12;

import java.util.*;

public class Task19 {
    public static int purgeExpiredSessions(Set<UserSession> sessions, int maxIdleMinutes){
        Iterator<UserSession> it = sessions.iterator();
        int removed = 0;
        while (it.hasNext()){
            if (it.next().idleMinutes()>maxIdleMinutes){
                it.remove();
                removed++;
            }
        }
        return removed;
    }
    public static void run(){
        Set<UserSession> activeSessions =new HashSet<>(List.of(
                new UserSession("ABS123",90),
                new UserSession("ABS231",30),
                new UserSession("BSA123", 60),
                new UserSession("SAB324",130),
                new UserSession("ABC123", 10),
                new UserSession("XYZ789", 25),
                new UserSession("ABC124", 100),
                new UserSession("QWE456", 15)
        ));
        int removed = purgeExpiredSessions(activeSessions, 80);
        int count=0;
        for (UserSession ses:activeSessions){
            count++;
            System.out.print(ses+"\t");
            if (count%3==0) System.out.println();
        }
        System.out.println("\nSessions removed: "+removed);

    }
}

record UserSession(String token, int idleMinutes) {
    @Override
    public int idleMinutes() {
        return idleMinutes;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(token);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        UserSession session = (UserSession) obj;
        return Objects.equals(token, session.token);
    }
}
