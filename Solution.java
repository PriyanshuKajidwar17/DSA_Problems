// import java.util.*;
// public class Contains_Duplicate {

//     public static void  duplicate(int nums[])
//     {
//         int unique_ele= set(nums);

//         int len_nums = nums.length;

//         System.out.println(unique_ele);
//         if(unique_ele==len_nums)
//         {
//             System.out.println("yes ");
//         }
//             }


//             private static int set(int[] nums)
//             {
//                 // TODO Auto-generated method stub
//                 throw new UnsupportedOperationException("Unimplemented method 'set'");
//             }
//             public static void main(String[] args) {
//         int nums[]={1,2,3,1};
//         duplicate(nums);
//     }
// }


import java.util.HashSet;
import java.util.Set;

public class Solution {
    
    public boolean containsDuplicate(int[] numbers) {
        // Initialize a HashSet to store unique elements.
        Set<Integer> uniqueNumbers = new HashSet<>();
      
        // Iterate through all the elements in the array.
        for (int number : numbers) {
            // Attempt to add the current element to the set.
            // If the add method returns false, it means the element is already present in the set.
            if (!uniqueNumbers.add(number)) {
                // Duplicate found, so return true.
                return true;
            }
        }
      
        // No duplicates were found, return false.
        return false;
    }
}