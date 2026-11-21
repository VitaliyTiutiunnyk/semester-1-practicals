package semester1.practice11;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.Vector;

public class Task27 {
    public static void run() {
        exploreCollectionHierarchy();
    }

    public static void exploreCollectionHierarchy() {
        check("ArrayList", new ArrayList<String>());
        check("LinkedList", new LinkedList<String>());
        check("Vector", new Vector<String>());
        check("Stack", new Stack<String>());
        check("HashSet", new HashSet<String>());
        check("ArrayDeque", new ArrayDeque<String>());
    }

    private static void check(String name, Object collection) {
        System.out.println(name
                + ": є List = " + (collection instanceof List)
                + ", є Set = " + (collection instanceof Set)
                + ", є Queue = " + (collection instanceof Queue)
                + ", є Collection = " + (collection instanceof Collection)
                + ", є Iterable = " + (collection instanceof Iterable));
    }
}
