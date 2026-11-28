package semester1.practice12.homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class Task3GeometryCanvasAndStats {
    public static void main(String[] args) {
        GeometryCanvas canvas1 = new GeometryCanvas("Головне полотно");

        System.out.println("================ 📐 ГЕОМЕТРИЧНЕ ПОЛОТНО: ООП + КОЛЕКЦІЇ 📐 ================");
        System.out.println("Додавання фігур на '" + canvas1.getTitle() + "':");

        addAndPrint(canvas1, new Circle("C-1", "Red", 3.0));
        addAndPrint(canvas1, new Circle("C-1", "Blue", 5.0));
        addAndPrint(canvas1, new Rectangle("R-1", "Blue", 4.0, 5.0));
        addAndPrint(canvas1, new Rectangle("R-2", "Green", 2.0, 3.0));
        addAndPrint(canvas1, new RightTriangle("T-1", "Red", 3.0, 4.0));
        addAndPrint(canvas1, new RightTriangle("T-2", "Yellow", 6.0, 8.0));

        System.out.println();
        System.out.println("[ДО ОЧИЩЕННЯ]");
        printStats(canvas1);

        System.out.println();
        System.out.println(">>> Видалення фігур із площею < 10.0 через Iterator.remove()...");
        canvas1.removeSmallShapes(10.0);

        System.out.println();
        System.out.println("[ПІСЛЯ ОЧИЩЕННЯ]");
        printStats(canvas1);

        HashSet<String> palette2 = new HashSet<>(List.of("Blue", "Yellow", "Purple"));
        HashSet<String> colors1 = canvas1.getUniqueColors();

        HashSet<String> common = new HashSet<>(colors1);
        common.retainAll(palette2);

        HashSet<String> onlyFirst = new HashSet<>(colors1);
        onlyFirst.removeAll(palette2);

        HashSet<String> all = new HashSet<>(colors1);
        all.addAll(palette2);

        System.out.println();
        System.out.println("--- Порівняння палітр (HashSet) ---");
        System.out.println("  Палітра полотна 2 [" + palette2.size() + "]:       " + palette2);
        System.out.println("  Спільні кольори (C1 ∩ C2):   " + common);
        System.out.println("  Тільки на полотні 1 (C1 \\ C2): " + onlyFirst);
        System.out.println("  Усі кольори разом (C1 U C2): " + all);
        System.out.println("============================================================================");
    }

    private static void addAndPrint(GeometryCanvas canvas, Shape shape) {
        if (canvas.addShape(shape)) {
            System.out.println("  ✅ Додано: " + shape);
        } else {
            System.out.println("  ⚠️ Відхилено (дублікат ID): " + shape.getId());
        }
    }

    private static void printStats(GeometryCanvas canvas) {
        System.out.println("  Фігур на полотні: " + canvas.getShapesCopy().size()
                + " | Сумарна площа: " + String.format(Locale.US, "%.2f", canvas.getTotalArea())
                + " | Сумарний периметр: " + String.format(Locale.US, "%.2f", canvas.getTotalPerimeter()));

        HashSet<String> colors = canvas.getUniqueColors();
        System.out.println("  Унікальні кольори [" + colors.size() + "]: " + colors);
    }
}

abstract class Shape {
    private final String id;
    private final String color;

    Shape(String id, String color) {
        this.id = id;
        this.color = color;
    }

    public String getId() {
        return id;
    }

    public String getColor() {
        return color;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Shape other = (Shape) obj;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(String id, String color, double radius) {
        super(id, color);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радіус має бути більшим за нуль: " + radius);
        }
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle[" + getId() + ", " + getColor() + ", r=" + radius + "]";
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    Rectangle(String id, String color, double width, double height) {
        super(id, color);
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Сторони мають бути більшими за нуль: "
                    + width + "x" + height);
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle[" + getId() + ", " + getColor() + ", " + width + "x" + height + "]";
    }
}

class RightTriangle extends Shape {
    private final double legA;
    private final double legB;

    RightTriangle(String id, String color, double legA, double legB) {
        super(id, color);
        if (legA <= 0 || legB <= 0) {
            throw new IllegalArgumentException("Катети мають бути більшими за нуль: "
                    + legA + "x" + legB);
        }
        this.legA = legA;
        this.legB = legB;
    }

    @Override
    public double getArea() {
        return legA * legB / 2;
    }

    @Override
    public double getPerimeter() {
        return legA + legB + Math.sqrt(legA * legA + legB * legB);
    }

    @Override
    public String toString() {
        return "RightTriangle[" + getId() + ", " + getColor() + ", " + legA + "x" + legB + "]";
    }
}

class GeometryCanvas {
    private String title;
    private ArrayList<Shape> shapes = new ArrayList<>();
    private HashSet<String> usedIds = new HashSet<>();

    GeometryCanvas(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public boolean addShape(Shape shape) {
        if (shape == null || !usedIds.add(shape.getId())) {
            return false;
        }
        shapes.add(shape);
        return true;
    }

    public int removeSmallShapes(double minArea) {
        int removed = 0;
        Iterator<Shape> iterator = shapes.iterator();

        while (iterator.hasNext()) {
            Shape shape = iterator.next();
            if (shape.getArea() < minArea) {
                System.out.println("  🗑️ Видалено: " + shape.getId()
                        + " (площа " + String.format(Locale.US, "%.2f", shape.getArea()) + ")");
                iterator.remove();
                usedIds.remove(shape.getId());
                removed++;
            }
        }
        return removed;
    }

    public double getTotalArea() {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.getArea();
        }
        return total;
    }

    public double getTotalPerimeter() {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.getPerimeter();
        }
        return total;
    }

    public HashSet<String> getUniqueColors() {
        HashSet<String> colors = new HashSet<>();
        for (Shape shape : shapes) {
            colors.add(shape.getColor());
        }
        return colors;
    }

    public ArrayList<Shape> getShapesCopy() {
        return new ArrayList<>(shapes);
    }
}
