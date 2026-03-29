
/*Easy — Check if All Numbers Are Negative

Problem:
Given an array, return the largest element if all elements are negative.
Otherwise, return the maximum subarray sum.

(This is a slight variation of Kadane where you handle “all negative numbers” case.) */

public class Kadans_prob1 {
    public static void main(String[] args) {
        int arr[]={-5,-4,-1,-9};
        kadans(arr);
    }
    public static void kadans(int arr[])
    {
        // check the negative condition for kadans
        int max=Integer.MIN_VALUE;
        boolean allNegative = true;
        for(int i=0;i<arr.length;i++)
        {
             if (arr[i] >= 0) {
                allNegative = false;
            }
            if(arr[i]>max)
            {
                max = arr[i];
            }
        }
        if(allNegative){
            System.out.println("All numbers are negative .....");
             System.out.println("maximum from negative number is : "+max);
             return;
        }
       
        
        // apply normal  kadans 
        int cs = 0;
        int ms = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            cs=cs+arr[i];
            if(cs<0)
            {
                cs=0; // reset to the 0 this s the main motive of kadans
            }
            ms=Math.max(cs, ms);
        }
        System.out.println("maximum sum of subarray is : "+ms);
        
        
    }
    
}
