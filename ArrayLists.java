import java.util.*;
public class ArrayLists {
    public static void main(String[] args)
    {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(5);
        list.add(0);
        list.add(6);
        System.out.println(list);
        System.out.println(list.get(3));
        list.add(1,10);
        list.remove(4);
        
        System.out.println(list.size());

    }
}