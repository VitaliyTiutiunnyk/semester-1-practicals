package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task17 {
    public static void run(){
        Repository<Integer, String> students = new Repository<>();
        students.save(1, "Анна");
        students.save(2, "Віталій");
        students.save(3, "Настя");
        System.out.println("Студент 2: " + students.findById(2));
        students.deleteById(1);
        System.out.println("Всі студенти: " + students.findAllSnapshot());

        Repository<String, Double> rates = new Repository<>();
        rates.save("USD", 41.2);
        rates.save("EUR", 44.5);
        System.out.println("Курс USD: " + rates.findById("USD"));
        System.out.println("Всі курси: " + rates.findAllSnapshot());
    }

    static class Repository<K, V> {
        private final Map<K, V> storage = new LinkedHashMap<>();

        public void save(K id, V entity) {
            if (id != null && entity != null) {
                storage.put(id, entity);
            }
        }

        public V findById(K id) {
            return storage.get(id);
        }

        public boolean deleteById(K id) {
            return storage.remove(id) != null;
        }

        public Map<K, V> findAllSnapshot() {
            return new LinkedHashMap<>(storage);
        }
    }
}
