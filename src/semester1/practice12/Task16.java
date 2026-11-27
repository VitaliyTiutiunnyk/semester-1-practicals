package semester1.practice12;

import java.util.*;

public class Task16 {
    public static void run(){
        Set<IntVector2D> vector2DS = new HashSet<>(List.of(
                new IntVector2D(3, 4),
                new IntVector2D(3,2),
                new IntVector2D(-4,3),
                new IntVector2D(3,5),
                new IntVector2D(-1,11),
                new IntVector2D(-3,2),
                new IntVector2D(-7,1),
                new IntVector2D(-2,-1),
                new IntVector2D(-3,-5)
                ));
        List<IntVector2D> vectors = new ArrayList<>(vector2DS);

        for (int i = 0; i < vectors.size(); i++) {
            for (int j = i + 1; j < vectors.size(); j++) {
                IntVector2D a = vectors.get(i);
                IntVector2D b = vectors.get(j);

                if (a.norm() != 0 && b.norm() != 0 &&
                        a.dotProduct(b) == 0) {
                    System.out.println(a + " ⟂ " + b);
                }
            }
        }
        int count = 0;
        for (IntVector2D vector2D: vector2DS){
            System.out.print(vector2D+"   ");
            count++;
            if (count%3==0) System.out.println();


        }
    }
}
final class IntVector2D{
    private final int dx;
    private final int dy;
    IntVector2D(int dx, int dy){ this.dx=dx; this.dy=dy;}

    @Override
    public int hashCode() {
        return Objects.hash(dx, dy);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        IntVector2D vector = (IntVector2D) obj;

        return dx == vector.dx && dy == vector.dy;
    }
    public int dotProduct(IntVector2D other) {
        return this.dx * other.dx + this.dy * other.dy;
    }
    @Override
    public String toString() {
        return "(" + dx + ", " + dy + ")";
    }
    public double norm(){
        return Math.sqrt(dx*dx+dy*dy);
    }
}
