public class KadansAlgo {
      public static void kadans(int numbers[]){
            int maxsum = Integer.MIN_VALUE;
            int cs = 0;
            for(int i=0;i<numbers.length;i++)
            {
                cs=cs+numbers[i];
                if(cs<0)
                {
                    cs=0; // kadans -ve -> replaces by 0 
                }
                maxsum = Math.max(cs,maxsum);
            }
            System.out.println("Our Max Subarray Sum is : "+maxsum);
        }
    public static void main(String[] args) {
        int arr[]={-2,-3,4,-1,-2,1,5,-3};
        kadans(arr);
    }
}
// Time complexity : O(n)
