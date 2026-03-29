public class selectionsort {
    public static void selection_sort(int arr[])
    {
        // if aashu tuze kuchh problem hongi in future toh selection sort kepasses banakar samazana
       for(int i=0;i<arr.length-1;i++)
       {
            int minpos = i;
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[minpos]>arr[j])
                {
                    minpos=j;
                }
            }
            // swapping
            int temp= arr[minpos];
            arr[minpos]=arr[i];
            arr[i]=temp;
       }
    }
    public static void main(String[] args) {
        int arr[]={5,2,3,1,4,10,99,23,43,11,7};
        selection_sort(arr);
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
