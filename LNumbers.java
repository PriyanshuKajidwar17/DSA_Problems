public class LNumbers {
    public static void main(String[] args)
    {
        // program for largest of number from the array 

        int arr[] = {1,2,4,5,2,2,22,99,87, 0,32,45,-1};
        // int min=  Integer.MAX_VALUE;
        // int max = Integer.MIN_VALUE;

        int min = arr[0];
        int max = arr[0];

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max = arr[i];
            }
            if(arr[i]<min)
            {
                min= arr[i];
            }
        }

        System.out.println("============  Maximum and Minimum Element ==================");
        System.out.println("Maximum element is : "+max);
        System.out.println("Minimum Element is : "+min);


    }
}
