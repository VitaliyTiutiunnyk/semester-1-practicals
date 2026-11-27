package semester1.practice12;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TreeSet;

public class Task36 {
    public static void run(){
        TreeSet<Interval> intervals = new TreeSet<>(List.of(
                new Interval(1, 4),
                new Interval(2, 6),
                new Interval(8, 10),
                new Interval(9, 12),
                new Interval(1, 4),
                new Interval(15, 18),
                new Interval(17, 20)
        ));

        System.out.println("Відрізки у TreeSet (дублікат [1.0; 4.0] уже прибрано): " + intervals);

        List<Interval> merged = new ArrayList<>();
        Iterator<Interval> iterator = intervals.iterator();
        Interval current = null;

        while (iterator.hasNext()) {
            Interval next = iterator.next();
            if (current == null) {
                current = next;
            } else if (next.getStart() <= current.getEnd()) {
                current = new Interval(current.getStart(), Math.max(current.getEnd(), next.getEnd()));
            } else {
                merged.add(current);
                current = next;
            }
        }
        if (current != null) {
            merged.add(current);
        }

        System.out.println("Неперетинні інтервали після злиття: " + merged);

        double totalLength = 0;
        for (Interval interval : merged) {
            totalLength += interval.getEnd() - interval.getStart();
        }
        System.out.println("Сумарна довжина об'єднання: " + totalLength);
    }
}

final class Interval implements Comparable<Interval> {
    private final double start;
    private final double end;

    Interval(double start, double end) {
        if (start > end) {
            throw new IllegalArgumentException(
                    "Початок інтервалу не може бути більшим за кінець: " + start + " > " + end);
        }
        this.start = start;
        this.end = end;
    }

    public double getStart() {
        return start;
    }

    public double getEnd() {
        return end;
    }

    @Override
    public int compareTo(Interval other) {
        int result = Double.compare(this.start, other.start);
        if (result == 0) {
            return Double.compare(this.end, other.end);
        }
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Interval other = (Interval) obj;
        return Double.compare(other.start, start) == 0
                && Double.compare(other.end, end) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    @Override
    public String toString() {
        return "[" + start + "; " + end + "]";
    }
}
