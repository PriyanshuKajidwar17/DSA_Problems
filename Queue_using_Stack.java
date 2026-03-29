import java.util.Stack;
import java.util.*;
public class Queue_using_Stack {
   static class Queue{
    // takes two stack 
    static Stack<Integer> stk1 = new Stack<>();
    static Stack<Integer> stk2 = new Stack<>();

    //isEmpty
    public static boolean isEmpty()
    {
        return stk1.isEmpty();
    }

    //add o(n)
    public static void add(int data)
    {
        while(!stk1.isEmpty()){
            stk2.push(stk1.pop());
        }

        stk1.push(data);

        while(!stk2.isEmpty()){
            stk1.push(stk2.pop());
        }
    }
    //remove
    public static int remove()
    {
        if(isEmpty()){
            System.out.println("Queue is eempty ");
            return -1;
        }
        return stk1.pop();
    }
    //peek
    public static int peek()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty ");
            return -1;
        }
        return stk1.peek();
    }

   }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(3);
        q.add(4);
        q.add(5);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
