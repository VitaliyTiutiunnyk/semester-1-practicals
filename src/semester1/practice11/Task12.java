package semester1.practice11;

import java.util.ArrayList;

public class Task12 {
    public static void run() {
        ArrayList<String> pipeline = new ArrayList<>();
        pipeline.add("Compile");
        pipeline.add("Package");
        pipeline.add("Deploy");
        System.out.println("Після додавання трьох етапів: " + pipeline
                + " | кількість елементів: " + pipeline.size());

        pipeline.add(0, "Checkout Git");
        System.out.println("Після вставки \"Checkout Git\" на початок: " + pipeline
                + " | кількість елементів: " + pipeline.size());

        pipeline.add(pipeline.indexOf("Package"), "Run Unit Tests");
        System.out.println("Після вставки \"Run Unit Tests\" перед \"Package\": " + pipeline
                + " | кількість елементів: " + pipeline.size());
    }
}
