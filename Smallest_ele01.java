

public class Smallest_ele01 {
    public static void main(String args[])
    {
        int arr[]={2,5,1,3,0};
        find_smallest(arr);
    }
    
    public static void find_smallest(int arr[])
    {
        int temp;
        
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>arr[i+1])
            {
                temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1]=temp;
            }
        }
        System.out.println("the smallest number is : "+arr[0]);
    }
}
