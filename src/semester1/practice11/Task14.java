package semester1.practice11;

public class Task14 {
    public static void run() {
        SimpleArrayList list = new SimpleArrayList();
        System.out.println("Початкова ємність внутрішнього масиву: " + list.getCapacity());

        for (int i = 1; i <= 12; i++) {
            list.add(i);
            System.out.println("Після додавання елемента " + i + ": size = " + list.size()
                    + ", capacity = " + list.getCapacity());
        }

        System.out.println("Елемент за індексом 0: " + list.get(0));
        System.out.println("Елемент за індексом 11: " + list.get(11));
    }
}
