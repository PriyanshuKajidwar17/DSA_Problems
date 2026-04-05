import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;

public class DuplicateInArray{
    public static void main(String[] args)
    {
        // interview tell them i used hashmap becouse T>C => o(n)
        int arr[]={1,2,3,2,4,5,1};
        HashSet<Integer> set = new HashSet<>();
        System.out.println("Aproach 1st============With T.C = o(n) optimized approach");
        for(int nums : arr)
        {
            if(!set.add(nums))
            {
                System.out.println("Duplicate "+nums);
            }
        }

        System.out.println(" Approach 2nd =============with T.C : o(n2)");
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    System.out.println("duplicate -> "+arr[i]);
                }
            }
        }























        // using HashMap
        // HashMap<Integer,Integer>map = new HashMap<>();

        // for(int num:arr)
        // {
        //     map.put(num,map.getOrDefault(num,0)+1);
        // }
        //System.out.println(map);
        //print
        //print

        
      /* for(int key : map.keySet())
       {
        if(map.get(key)>1)
        {
            System.out.println("Duplicate "+key);
        }
       }
        */


        /*
        or
        for(int i=0;i<arr.length;i++)
        {
            if(set.contains(arr[i]))
            {
                System.out.println("Duplicate  "+arr[i]);
            }else{
                set.add(arr[i]);
            }
        }*/
    }
}