public class LargestNu {
    //Find the Largest Element in an Array [Done]
    public static void main(String[] args) {
        int arr[]={1,2,3,4,10,9,66,3,1,-1};
          int largest = Integer.MIN_VALUE;
            int smallest =Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++)
        {

            if(arr[i]>largest)
            {
                largest=arr[i];
            }
            if(arr[i]<smallest)
            {
                smallest=arr[i];
            }
        }
        System.out.println("Largest Element is : "+largest);
        System.out.println("smallest Element is : "+smallest);

    }
}
