public class KadansAlgo {
    public static int kadansal(int arr[])
    {
        int cursum=0;
        int maxsum = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            cursum+=arr[i];
            if(cursum>maxsum)
            {
                maxsum=cursum;
            }
            if(cursum<0) // Kadans bhai sahab ...
            {
                cursum=0;
            }
            
        }
        return maxsum;
    }
    public static void main(String[] args) {
        // kadans algo helps to find maxim sum of sub array :
        // we make current sum < 0 => currentsum=0
        // Find the maximum sum of a contiguous subarray in an array

        int arr[]= {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(kadansal(arr));
    }
}
