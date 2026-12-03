package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task23 {
    public static void run(){
        HashMap<String, Shape> canvas = new HashMap<>();
        canvas.put("C-1", new Circle("C-1", 5.0));
        canvas.put("C-2", new Circle("C-2", 1.5));
        canvas.put("R-1", new Rectangle("R-1", 4.0, 6.0));
        canvas.put("R-2", new Rectangle("R-2", 2.0, 3.0));

        System.out.println("Фігура за ключем C-1: " + canvas.get("C-1"));

        double totalArea = 0;
        for (Shape shape : canvas.values()) {
            totalArea += shape.getArea();
        }
        System.out.println("Сумарна площа всіх фігур: " + totalArea);

        Iterator<Map.Entry<String, Shape>> iterator = canvas.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Shape> entry = iterator.next();
            if (entry.getValue().getArea() < 15.0) {
                System.out.println("Видалено фігуру " + entry.getKey()
                        + " з площею " + entry.getValue().getArea());
                iterator.remove();
            }
        }

        System.out.println("Фігури після видалення малих: " + canvas);
    }
}

abstract class Shape {
    private String id;

    Shape(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public abstract double getArea();
}

class Circle extends Shape {
    private double radius;

    Circle(String id, double radius) {
        super(id);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle[" + getId() + ", r=" + radius + "]";
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    Rectangle(String id, double width, double height) {
        super(id);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return "Rectangle[" + getId() + ", " + width + "x" + height + "]";
    }
}
