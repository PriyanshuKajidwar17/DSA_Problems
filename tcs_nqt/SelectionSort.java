import java.util.Arrays;

public class SelectionSort {
    public static void s_sort(int arr[])
    {
        int n=arr.length;

        // outer loop
        for(int i=0;i<n-1;i++)
        {
            int minindex=i;
            for(int j=i+1;j<n;j++)
            {
                if(arr[minindex]>arr[j])
                {
                    minindex=j;
                }
            }
            //swap
            int temp = arr[minindex];
            arr[minindex]=arr[i];
            arr[i]=temp;
        }

    }
    public static void main(String[] args) {
        int arr[]={4,1,3,2,0,0,1};
        s_sort(arr);
        System.out.println("=================Sorted array is =============");
        System.out.println(Arrays.toString(arr));
    }
}
