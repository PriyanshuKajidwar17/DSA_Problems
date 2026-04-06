import java.util.*;
public class Bubblesort {
    public static void bubble_sort(int arr[])
    {
        int n=arr.length;
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-1-i;j++)
            {
                //swapping with adjacent elemnt
                if(arr[j]>arr[j+1])
                {
                   arr[j]=arr[j]+arr[j+1];
                   arr[j+1]=arr[j]-arr[j+1];
                   arr[j]=arr[j]-arr[j+1];
                }
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={2,4,7,1};
        bubble_sort(arr);
        //System.out.println(Arrays.toString(arr)); print in string formt
        System.out.println("sorted array.......");
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
