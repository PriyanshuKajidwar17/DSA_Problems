import java.util.LinkedList;
import java.util.*;
public class Stack_using_deque {
    static class Stack{
        static Deque<Integer> d = new LinkedList<>();
        //push  -> addLast()
        public static void push(int data)
        {
            d.addLast(data);
        }
        //pop-> removeLast()
        public static int pop()
        {
            return d.removeLast();
        }

        //peek -> getLast()
        public static int peek(){
            return d.getLast();
        }
        public static boolean isEmpty()
        {
            return d.isEmpty(); 
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        System.out.println("peek the topmost element : "+s.peek());
       while (!s.isEmpty()) {
        System.out.println(s.pop());
       }
    }
}
