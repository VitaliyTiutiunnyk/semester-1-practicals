package semester1.practice12;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class Task12 {
    public static void run(){
        HashSet<BrokenPoint2D> brokenPoint2DS = new HashSet<>(List.of(
                new BrokenPoint2D(0,0),
                new BrokenPoint2D(3,4),
                new BrokenPoint2D(0,0),
                new BrokenPoint2D(3,4)
        ));
        HashSet<ValidPoint2D> validPoint2DS =new HashSet<>(List.of(
                new ValidPoint2D(0,0),
                new ValidPoint2D(3,4),
                new ValidPoint2D(0,0),
                new ValidPoint2D(3,4)
        ));
        System.out.println("Розмір без перевизначень: "+brokenPoint2DS.size());
        System.out.println("З перевизначенням: "+validPoint2DS.size());
        System.out.println("Результат broken: "+brokenPoint2DS.contains(new BrokenPoint2D(3, 4)));
        System.out.println("Результат valid: "+validPoint2DS.contains(new ValidPoint2D(3,4)));
    }
}
class BrokenPoint2D{
    private double x;
    private double y;
    BrokenPoint2D(double x, double y){
        this.x=x;
        this.y=y;
    }
}
class ValidPoint2D{
    private double x;
    private double y;


    ValidPoint2D(double x, double y){
        this.x=x;
        this.y=y;
    }
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ValidPoint2D point = (ValidPoint2D) obj;

        return Double.compare(x, point.x) == 0 &&
                Double.compare(y, point.y) == 0;
    }
}
