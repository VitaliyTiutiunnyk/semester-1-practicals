package semester1.practice12;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

public class Task40 {
    public static void run(){
        System.out.println("Фінальний архітектурний підсумок практики 12");

        List<SummaryTag> rawTags = new ArrayList<>(List.of(
                new SummaryTag("db", "База даних"),
                new SummaryTag("api", "Зовнішній API"),
                new SummaryTag("db", "База даних"),
                new SummaryTag("cache", "Кеш"),
                new SummaryTag("api", "Зовнішній API")
        ));
        Set<SummaryTag> uniqueTags = new LinkedHashSet<>(rawTags);
        System.out.println("\nСирі теги (" + rawTags.size() + "): " + rawTags);
        System.out.println("Унікальні теги (" + uniqueTags.size() + "): " + uniqueTags);

        Set<String> firstTeam = new LinkedHashSet<>(List.of("Java", "Kotlin", "Python", "Go"));
        Set<String> secondTeam = new LinkedHashSet<>(List.of("Python", "Go", "Rust", "Swift"));

        Set<String> union = new LinkedHashSet<>(firstTeam);
        union.addAll(secondTeam);
        Set<String> intersection = new LinkedHashSet<>(firstTeam);
        intersection.retainAll(secondTeam);
        Set<String> difference = new LinkedHashSet<>(firstTeam);
        difference.removeAll(secondTeam);

        System.out.println("\nОб'єднання технологій двох команд: " + union);
        System.out.println("Перетин технологій двох команд: " + intersection);
        System.out.println("Технології лише першої команди: " + difference);

        List<SummaryEntity> entities = new ArrayList<>(List.of(
                new SummaryDrone("Дрон-1", 82),
                new SummaryBeacon("Маяк-1", 12),
                new SummaryDrone("Дрон-2", 35),
                new SummaryBeacon("Маяк-2", 68)
        ));

        Iterator<SummaryEntity> iterator = entities.iterator();
        while (iterator.hasNext()) {
            SummaryEntity entity = iterator.next();
            if (entity.rating() < 20) {
                System.out.println("\nВидалено об'єкт із низьким рейтингом: " + entity.getName());
                iterator.remove();
            }
        }

        System.out.println("\nПоліморфна обробка об'єктів, що залишились:");
        for (SummaryEntity entity : entities) {
            StringBuilder line = new StringBuilder();
            line.append("  ").append(entity.getName())
                    .append(": рейтинг ").append(entity.rating());
            if (entity instanceof Boostable boostable) {
                boostable.boost();
                line.append(" -> після підсилення ").append(entity.rating());
            }
            System.out.println(line);
        }

        System.out.println("\nВласний Iterable, діапазон від 1 до 5:");
        for (int value : new SummaryRange(1, 5)) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}

final class SummaryTag {
    private final String code;
    private final String label;

    SummaryTag(String code, String label) {
        this.code = code;
        this.label = label;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SummaryTag other = (SummaryTag) obj;
        return Objects.equals(code, other.code);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(code);
    }

    @Override
    public String toString() {
        return code + " (" + label + ")";
    }
}

abstract class SummaryEntity {
    private final String name;

    SummaryEntity(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double rating();
}

interface Boostable {
    void boost();
}

class SummaryDrone extends SummaryEntity implements Boostable {
    private double rating;

    SummaryDrone(String name, double rating) {
        super(name);
        this.rating = rating;
    }

    @Override
    public double rating() {
        return rating;
    }

    @Override
    public void boost() {
        rating += 25;
    }
}

final class SummaryBeacon extends SummaryEntity {
    private final double rating;

    SummaryBeacon(String name, double rating) {
        super(name);
        this.rating = rating;
    }

    @Override
    public double rating() {
        return rating;
    }
}

class SummaryRange implements Iterable<Integer> {
    private final int from;
    private final int to;

    SummaryRange(int from, int to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            private int current = from;

            @Override
            public boolean hasNext() {
                return current <= to;
            }

            @Override
            public Integer next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return current++;
            }
        };
    }
}
