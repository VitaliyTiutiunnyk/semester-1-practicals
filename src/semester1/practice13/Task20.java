package semester1.practice13;

import java.util.HashMap;
import java.util.Objects;

public class Task20 {
    public static void run(){
        HashMap<Point2D, String> mapCells = new HashMap<>();
        mapCells.put(new Point2D(10,15), "Ліс");
        mapCells.put(new Point2D(7,14),"Річка");
        mapCells.put(new Point2D(3,8), "Місто");
        System.out.println(mapCells.get(new Point2D(10,15)));
        System.out.println(mapCells);

    }
}
final class Point2D{
    private final int x;
    private final int y;
    Point2D(int x, int y){
        this.x=x;
        this.y=y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Point2D point)) return false;
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "{"+getX()+"; "+getY()+"}";
    }
}
