import java.util.*;
public class Queue_collection {
    public static void main(String[] args) {
        //Queue<Integer> q = new LinkedList<>();
        Queue<Integer> q = new ArrayDeque<>();

        // adding element 
        q.add(10);
        q.offer(20);
        q.offer(30);
        //System.out.println(q);
        q.remove();
        while(!q.isEmpty())
        {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
