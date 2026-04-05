import java.util.*;
public class RemoveDuplicate {
    public static void main(String[] args) {
        int arr[]={1,1,5,6,3,2,3};
        Arrays.sort(arr);
        HashSet<Integer> set = new HashSet<>();
        for(int nums : arr)
        {
            set.add(nums);
        }
        System.out.println(set);
        for(int nu: set)
        {
            System.out.print(nu+" ");
        }

        // iterator
        System.out.println("using itterator ");
        Iterator<Integer> it = set.iterator();
        while(it.hasNext())
        {
            System.out.print(it.next()+" ");
        }
    }
}
