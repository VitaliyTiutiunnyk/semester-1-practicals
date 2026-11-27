package semester1.practice12;

import java.util.*;

public class Task31 {
    public static void run(){
        HashSet<Book> books = new HashSet<>(List.of(
                new Book("978-1", "Java для початківців", 2020),
                new Book("978-2", "Clean Code", 2008),
                new Book("978-3", "Effective Java", 2018),
                new Book("978-1", "Java інший опис", 2024),
                new Book("978-4", "Head First Java", 2021)
        ));
        TreeSet<Book> sortedBooks = new TreeSet<>(books);

        sortedBooks.removeIf(book -> book.getYear() < 2015);

        System.out.println("Книги після фільтрації:");

        for (Book book : sortedBooks) {
            System.out.println(book.getTitle() + " - " + book.getYear());
        }

    }
}
final class Book implements Comparable<Book>{
    private final String isbn;
    private final String title;
    private final int year;
    Book(String isbn, String title, int year){
        this.isbn=isbn;
        this.title=title;
        this.year=year;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getYear() {
        return year;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(isbn);
    }

    @Override
    public boolean equals(Object obj) {
        if (this==obj)return true;
        if (obj==null||getClass()!=obj.getClass())return false;
        Book book =(Book) obj;
        return Objects.equals(isbn, book.isbn);
    }
    @Override
    public int compareTo(Book book) {
        int result = Integer.compare(book.year, this.year);

        if (result == 0) {
            return this.title.compareTo(book.title);
        }

        return result;
    }
}
