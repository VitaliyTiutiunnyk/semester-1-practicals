package semester1.practice12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.TreeSet;

public class Task34 {
    public static void run(){
        int[][] matrix = {
                {3, 0, 7, 12, 3},
                {5, 9, 0, 4, 18},
                {11, 6, 2, 0, 8},
                {3, 14, 0, 7, 21}
        };

        System.out.println("Матриця 4x5:");
        for (int[] row : matrix) {
            System.out.println("  " + Arrays.toString(row));
        }

        TreeSet<Integer> uniqueValues = new TreeSet<>();
        for (int[] row : matrix) {
            for (int value : row) {
                uniqueValues.add(value);
            }
        }
        System.out.println("\nУнікальні значення матриці у відсортованому вигляді: " + uniqueValues);

        Set<Integer> firstRow = new HashSet<>();
        for (int value : matrix[0]) {
            firstRow.add(value);
        }
        Set<Integer> lastRow = new HashSet<>();
        for (int value : matrix[matrix.length - 1]) {
            lastRow.add(value);
        }
        firstRow.retainAll(lastRow);
        System.out.println("Значення, спільні для першого і останнього рядка: " + firstRow);

        List<String> zeroCoordinates = new ArrayList<>();
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 0) {
                    zeroCoordinates.add("(" + row + ";" + col + ")");
                }
            }
        }
        System.out.println("\nКоординати нульових елементів до перетворення: " + zeroCoordinates);

        ListIterator<String> listIterator = zeroCoordinates.listIterator();
        while (listIterator.hasNext()) {
            String coordinate = listIterator.next();
            String cleaned = coordinate.replace("(", "").replace(")", "");
            String[] parts = cleaned.split(";");
            listIterator.set("[row=" + parts[0] + ", col=" + parts[1] + "]");
        }
        System.out.println("Ті самі координати після ListIterator.set: " + zeroCoordinates);
    }
}
