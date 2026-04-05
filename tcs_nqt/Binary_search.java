import java.util.*;
public class Binary_search {
    public static int bsearch(int arr[],int target)
    {
        //sort array
        Arrays.sort(arr);
        int start=0;
        int end=arr.length-1;
        
        while(start<=end)
        {
            int mid = (start+end)/2;
            if(arr[mid]==target)
            {
                return mid;  
            }else if(arr[mid]>target){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[]={6,4,2,1,3,9,7};
        int target =43;
       int res = bsearch(arr,target);
        if(res!=-1){
            System.out.println("target element found on index "+res);
        }else{
            System.out.println("not found");
        }
    }
}
