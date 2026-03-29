public class MaxsumArray {
    public static void Maxsum(int nums[])
    {
        
            int currsum = 0;
            int maxsum = Integer.MIN_VALUE;// here only store the very smallest value that in - infinite value
        for(int i=0;i<nums.length;i++)
        {
            int start = i;   
            for(int j=i; j<nums.length;j++)
            {
                int end = j;
                currsum = 0;
                for(int k = start ; k<=end; k++)
                {
                    //System.out.print(" "+nums[k]);
                    currsum+=nums[k];
                }
                System.out.println(currsum);
                if(maxsum<currsum)
                {
                    maxsum = currsum;
                }
            }
        }
        System.out.println("Maxsum = "+maxsum);
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        Maxsum(arr);
    }
}
