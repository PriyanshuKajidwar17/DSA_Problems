import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

// reverse array eleemnt by collection framework 

public class Arr_Reverse {
    // by collectino framework

    // public static void main(String[] args)
    // {
    // Integer arr[]= {1,2,3,4,5,6,7,9};
    // List<Integer> list = Arrays.asList(arr);
    // Collections.reverse(list);

    // for (Integer i : list) {
    // System.out.print(i+" ");
    // }
    // }

    // =============== by two pointer approach

    /*
     * Approach : two pointer approach
     * 1) start = 0
     * 2) end = array.length-1
     * 3) loop -> while(start<end)
     * 4) swapping logic :
     * int temp = arr[start];
     * arr[start] = arr[end];
     * arr[end]=temp
     * 
     * logic 2nd swapping : x =2, y =4
     * x = x+y; => x=6
     * y=x-y; => y =6-4=> 2 : y=2
     * x=x-y; => x = 6 -2 => 4 : x=4
     * 5) start++ and end--
     * 
     * 6) print => by the help of for loop
     * 
     * 
     * code is below =>
     * 
     */
    public static void main(String[] args) {
        int arr[] = { 2, 3, 4, 5, 6, 7, 8 };
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            // swapping logic 
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;

        }
        System.out.println(" reverse elements are ");
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }

    }

}
