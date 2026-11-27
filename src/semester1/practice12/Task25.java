
package semester1.practice12;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Task25 {
    public static void run() {

    ArithmeticProgression ap = new ArithmeticProgression(2, 3, 5);
    double sum = 0;
    for (double ap1:ap){
        sum+=ap1;

    }
        System.out.println("Sum of progression: "+sum);
        double expectedSum = ap.getCount() *
                (2 * ap.getFirst() + (ap.getCount() - 1) * ap.getStep()) / 2;

        System.out.println("Formula sum: " + expectedSum);

}
}

class ArithmeticProgression implements Iterable<Double>{
    private final double first;
    private final double step;
    private final int count;
    ArithmeticProgression(double first, double step, int count ){
        this.first = first;
        this.step = step;
            if (count < 0) throw new IllegalArgumentException("Count cannot be negative");
            this.count = count;
    }
    public double getFirst() {
        return first;
    }

    public double getStep() {
        return step;
    }

    public int getCount() {
        return count;
    }
    @Override
    public Iterator<Double> iterator() {
        return new Iterator<Double>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < count;
            }

            @Override
            public Double next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }

                double value = first + index * step;
                index++;
                return value;
            }
        };
    }

    }


