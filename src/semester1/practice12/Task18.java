package semester1.practice12;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class Task18 {
    public static void run(){
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
           try {
               for (Integer nums:numbers) {
                   if (nums % 2 == 0) numbers.remove(nums);
               }
           }catch (ConcurrentModificationException e){
               System.out.println("error228");
           }
        Iterator<Integer> it =numbers.iterator();
           while (it.hasNext()){
               if (it.next()%2==0) it.remove();
           }
        System.out.println(numbers);
       }
    }

