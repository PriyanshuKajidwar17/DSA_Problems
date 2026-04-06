public class MissingNo {
    public static void main(String[] args) {
        int arr[]={1,2,4,5};
        int n=5;

        int expected_sum = n*(n+1)/2;
        
        // finding actual sum
        int actual_sum =0;
        for(int i=0;i<arr.length;i++)
        {
            actual_sum+=arr[i];
        }

        int missing_number= expected_sum-actual_sum;
        System.out.println("missing number "+missing_number);

    }
}
