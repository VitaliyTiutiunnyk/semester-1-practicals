package semester1.practice12;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

public class Task30 {
    public static void run(){
        List<Student> students = List.of(
                new Student("Олексій", 95),
                new Student("Андрій", 82),
                new Student("Віталій", 91),
                new Student("Дмитро", 76),
                new Student("Максим", 98)
        );

        ElementFilter<Student> studentFilter = student -> student.getGpa() >= 90;
        FilteredIterator<Student> studentIterator =
                new FilteredIterator<>(students.iterator(), studentFilter);

        System.out.println("Студенти з середнім балом 90 і вище:");
        while (studentIterator.hasNext()) {
            System.out.println("  " + studentIterator.next());
        }

        Set<Integer> numbers = new LinkedHashSet<>(List.of(7, 10, 14, 21, 25, 28, 33, 42, 49, 50));
        ElementFilter<Integer> multipleOfSeven = number -> number % 7 == 0;
        FilteredIterator<Integer> multiples =
                new FilteredIterator<>(numbers.iterator(), multipleOfSeven);

        System.out.println("\nЧисла з множини, кратні 7:");
        while (multiples.hasNext()) {
            System.out.println("  " + multiples.next());
        }
    }
}

interface ElementFilter<T> {
    boolean accept(T element);
}

class FilteredIterator<T> implements Iterator<T> {
    private final Iterator<T> iterator;
    private final ElementFilter<T> filter;

    private T nextElement;
    private boolean hasNextElement;

    public FilteredIterator(Iterator<T> iterator, ElementFilter<T> filter) {
        this.iterator = iterator;
        this.filter = filter;
        advance();
    }

    private void advance() {
        hasNextElement = false;
        while (iterator.hasNext()) {
            T element = iterator.next();
            if (filter.accept(element)) {
                nextElement = element;
                hasNextElement = true;
                return;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return hasNextElement;
    }

    @Override
    public T next() {
        if (!hasNextElement) {
            throw new NoSuchElementException();
        }
        T result = nextElement;
        advance();
        return result;
    }
}

class Student {
    private String name;
    private double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return "Студент: " + name + ", середній бал: " + gpa;
    }
}
