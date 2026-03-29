import java.util.*;
public class Queue_using_deque {
   static public class Queue{ // FIFO
        static Deque<Integer> d = new LinkedList<>();

        //enque ->  addlast
        public static void enqueue(int data)
        {
            d.addLast(data);
        }
        //dequeue -> removeFirst
        public static int dequeue()
        {
            return d.removeFirst();
        }
        //peek -> getfirst
        public static int peek(){
            return d.getFirst();
        }
        public static boolean isEmpty(){
            return d.isEmpty();
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        while(!q.isEmpty())
        {
            System.out.println(q.peek());
            q.dequeue();
        }
        
    }
}
