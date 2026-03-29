public class LargestInArray {
    public static void largest_in_array(int arr[])
    {
        int smallest = Integer.MAX_VALUE;
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<smallest)
            {
                smallest=arr[i];
            }
            if(arr[i]>largest){
                largest=arr[i];
            }
            // if(smallest > arr[i])
            // {
            //     smallest=arr[i];
            // }
            // if(largest<arr[i]){
            //     largest=arr[i];
            // }
        }
        System.out.println("The Smallest element in the array is : "+smallest);
        System.out.println("The greatest element in the array is : "+largest);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,0};
        
        largest_in_array(arr);
    }
}
