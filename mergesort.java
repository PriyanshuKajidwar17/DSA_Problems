import java.util.Arrays;
public class mergesort {
    public static void mergeSort(int arr[],int si,int ei)
    {
        if(si>=ei)
        {
            return;
        }
        //which type of we work doing here
        // calculating mid 
        int mid= si+(ei-si)/2;
        mergeSort(arr, si, mid);
        mergeSort(arr,mid+1,ei);
        merge(arr,si,mid,ei);
    }
    public static void merge(int arr[],int si, int mid, int ei)
    {
        
       
            int temp[]=new int[ei-si+1];    // size of the array
            int i=si; // iterator for left part
            int j=mid+1;    //iterator for right part
            int k=0;

            // loop for merging element 

            while(i <= mid && j<= ei)
            {
                if(arr[i]<arr[j])
                {
                    temp[k]=arr[i];
                    i++;
                }else{
                    temp[k]=arr[j];
                    j++;
                }
                k++;                
            }
        while(i<=mid)
        {
            temp[k++]=arr[i++];
        }
        while(j<=ei)
        {
            temp[k++]=arr[j++];
        }
        for(k=0,i=si; k<temp.length;k++,i++)
            arr[i]=temp[k];
        
    }
    public static void main(String[] args)
    {
        int arr[]={3,1,5,7,2,4,9,8};
        mergeSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
