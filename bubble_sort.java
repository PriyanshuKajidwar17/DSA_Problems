public class bubble_sort {

    public static void bubble_sort(int num[])
    {
        for(int i=0;i<num.length-1;i++)
        {
            for(int j=0;j<num.length-1-i;j++)
            {
                if(num[j]>num[j+1])
                {
                    num[j]=num[j]+num[j+1];
                    num[j+1]=num[j]-num[j+1];
                    num[j]=num[j]-num[j+1];
                }
            }
        }
    }

    public static void main(String[] args) {
        int arr[]={4,2,9,7,1};
        bubble_sort(arr);
        for(int i = 0 ; i<arr.length;i++)
        {
            System.out.print(arr[i]);
        }
        //System.out.println("Sorted array is : "+bubble_sort(arr));
    }
}
