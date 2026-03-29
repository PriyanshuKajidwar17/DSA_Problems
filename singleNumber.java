public class singleNumber {

   public static int singlenums(int[] nums)
   {
    int values=0;
    for(int x:nums)
    {
        values^=x;
    }
    return values;
   }
    public static void main(String[] args) {
        int nums[]={2,2,9,3,4,4,3};
       System.out.println( singlenums(nums));
    }
}
