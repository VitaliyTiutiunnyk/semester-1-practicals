package semester1.practice14;

import java.util.HashMap;
import java.util.Objects;

public class Task16 {
    public static void run(){
        HashMap<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("A1");
        map.put(key, "Секрет");
        System.out.println("До зміни: " + map.get(key));
        key.setCode("B2");
        System.out.println("Після зміни ключа: " + map.get(key));
        HashMap<SafeKey, String> safeMap = new HashMap<>();
        SafeKey safeKey = new SafeKey("A1");
        safeMap.put(safeKey, "Секрет");
        System.out.println("Незмінний ключ: " + safeMap.get(new SafeKey("A1")));
    }
    static class MutableKey {
        private String code;
        MutableKey(String code) {
            this.code = code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            MutableKey that = (MutableKey) o;
            return Objects.equals(code, that.code);
        }
        @Override
        public int hashCode() {
            return Objects.hash(code);
        }
    }
    record SafeKey(String code) {
    }
}
