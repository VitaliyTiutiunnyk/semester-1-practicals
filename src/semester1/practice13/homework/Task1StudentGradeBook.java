package semester1.practice13.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Task1StudentGradeBook {
    public static void main(String[] args) {
        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");

        System.out.println("================ 🎓 ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================");
        System.out.println("Студент: " + book.getStudentName());

        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        if (!book.setGrade("Java", 120)) {
            System.out.println("  ⚠️ Відхилено некоректну оцінку: Java -> 120");
        }

        System.out.println();
        System.out.println("--- Стан до відсіву (" + book.getGradesCopy().size() + " предметів) ---");
        System.out.println("  • Середній бал:      " + decimal(book.getAverageGrade()));
        System.out.println("  • Найкращий предмет: " + book.getBestSubject()
                + " (" + book.getGrade(book.getBestSubject()) + ")");
        System.out.println("  • Оцінка з \"Англійська\" (getOrDefault): "
                + book.getGrade("Англійська"));

        System.out.println();
        System.out.println("--- Очищення нескладених предметів (< 60) через Iterator ---");
        List<String> failingSubjects = failingSubjects(book, 60);
        int removed = book.removeFailingSubjects(60);
        System.out.println("  🗑️ Видалено предметів: " + removed
                + " (" + String.join(", ", failingSubjects) + ")");
        System.out.println("  • Залишилось предметів: " + book.getGradesCopy().size());
        System.out.println("  • Новий середній бал:   " + decimal(book.getAverageGrade()));

        System.out.println();
        System.out.println("--- Перевірка захисної копії ---");
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println("  Розмір copy після clear(): " + copy.size()
                + " | Розмір у журналі: " + book.getGradesCopy().size() + " ✅");
        System.out.println("================================================================");
    }

    private static String decimal(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private static List<String> failingSubjects(StudentGradeBook book, int minPassScore) {
        List<String> subjects = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : book.getGradesCopy().entrySet()) {
            if (entry.getValue() < minPassScore) {
                subjects.add(entry.getKey());
            }
        }
        Collections.sort(subjects);
        return subjects;
    }
}

class StudentGradeBook {
    private String studentName;
    private HashMap<String, Integer> grades = new HashMap<>();

    StudentGradeBook(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    public boolean setGrade(String subject, int score) {
        if (subject == null || subject.isEmpty() || score < 0 || score > 100) {
            return false;
        }
        grades.put(subject, score);
        return true;
    }

    public int getGrade(String subject) {
        return grades.getOrDefault(subject, 0);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int score : grades.values()) {
            sum += score;
        }
        return (double) sum / grades.size();
    }

    public String getBestSubject() {
        String bestSubject = "Немає";
        int bestScore = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            if (entry.getValue() > bestScore) {
                bestScore = entry.getValue();
                bestSubject = entry.getKey();
            }
        }
        return bestSubject;
    }

    public int removeFailingSubjects(int minPassScore) {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> iterator = grades.entrySet().iterator();

        while (iterator.hasNext()) {
            if (iterator.next().getValue() < minPassScore) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    public HashMap<String, Integer> getGradesCopy() {
        return new HashMap<>(grades);
    }
}
