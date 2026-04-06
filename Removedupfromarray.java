import java.util.HashSet;
import java.util.LinkedHashSet;

public class Removedupfromarray {
    public static void main(String[] args) {
        int arr[]={1,2,3,2,4,5,6,1};
        HashSet<Integer> set = new HashSet<>();

        System.out.println("=========1st approach =================");
        for(int num: arr)
        {
            set.add(num);
            // both are fine
            // if(set.add(num))
            // {
            //     System.out.println(" "+num);
            // }
        }
        System.out.println(set);
        System.out.println("===================2nd approach===================");
        LinkedHashSet<Integer> lset = new LinkedHashSet<>();
        for(int nums :arr)
        {
            lset.add(nums);
        }
        System.out.println(lset);

        
    }
}
