import java.util.*;
public class Deque_Classroom {
    public static void main(String[] args) {
        Deque<Integer> d = new LinkedList<>();
        d.addFirst(1);
        d.addLast(2);
        d.addFirst(3);
        d.removeFirst(); 
        d.addFirst(9);
        System.out.println("Geting first element : "+d.getFirst());
        System.out.println("Get Last Element : "+d.getLast());
        System.out.println(d);

    }
}
