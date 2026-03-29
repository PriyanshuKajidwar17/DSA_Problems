import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
public class Stacking {
    public static void main(String[] args) {
    //     Queue<Integer> q = new  PriorityQueue<>(3);
    //     q.add(1);
    //     q.add(4);
    //     q.add(0);
    //     q.add(9);
    //     q.add(2);

    //    // System.out.println(q);
    //      while(!q.isEmpty())
    //      {
    //         System.out.println(q.poll());
    //      }

         Queue<Integer> q = new ArrayBlockingQueue<>(2);

        // Using add()
        q.add(1);
        q.add(2);

        // This will FAIL
        q.add(3);   // ❌ Exception
        while(!q.isEmpty())
         {
            System.out.println(q.poll());
         }

    }
}
