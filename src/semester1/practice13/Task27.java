package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task27 {
    public static void run(){
        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3, 4));
        vectors.put("v2", new Vector2D(1, 1));
        vectors.put("v3", new Vector2D(-5, 12));
        vectors.put("v4", new Vector2D(0, 7));
        vectors.put("v5", new Vector2D(8, 6));

        HashMap<String, Double> lengths = new HashMap<>();
        String longestName = null;
        double maxLength = Double.MIN_VALUE;

        for (Map.Entry<String, Vector2D> entry : vectors.entrySet()) {
            double length = entry.getValue().length();
            lengths.put(entry.getKey(), length);
            if (length > maxLength) {
                maxLength = length;
                longestName = entry.getKey();
            }
        }

        System.out.println("Довжини векторів: " + lengths);
        System.out.println("Найдовший вектор: " + longestName + " (" + maxLength + ")");
    }
}

class Vector2D {
    private double x;
    private double y;

    Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}
