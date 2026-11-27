package semester1.practice12;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Task27 {
    public static void run(){
        List<AbstractShape> shapes = new ArrayList<>();
        shapes.add(new Circle(2));
        shapes.add(new Circle(3));
        shapes.add(new Rectangle(4, 5));
        shapes.add(new Rectangle(2, 3));
        shapes.add(new FixedStampSquare(4));
        shapes.add(new FixedStampSquare(2));
        shapes.removeIf(shape -> shape.area() < 15.0);
        for (AbstractShape shape : shapes) {
            if (shape instanceof Scalable sc) {
                sc.scale(1.5);
            }
            System.out.println(shape.name + ": " + shape.area());
        }
    }
}
abstract class AbstractShape {
    protected String name;

    public AbstractShape(String name) {
        this.name = name;
    }

    public abstract double area();
}
interface Scalable {
    void scale(double factor);
}
class Circle extends AbstractShape implements Scalable {
    private double radius;
    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
    @Override
    public void scale(double factor) {
        radius *= factor;
    }
}
class Rectangle extends AbstractShape implements Scalable {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }
}
final class FixedStampSquare extends AbstractShape {
    private final double side;

    public FixedStampSquare(double side) {
        super("FixedStampSquare");
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }
}
