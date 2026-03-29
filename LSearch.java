public class LSearch{

    public static int BinarySearch(int arr[],int key)
    { 
        int n = arr.length;
        int start=0;
        int end=arr.length-1;
        while(start<=end)
        {
          
            int mid=(start+end)/2;
            if(arr[mid]==key)
            {
                return mid;
            }
            else if(key>arr[mid])
            {
                end= mid+1;
            }
            else{
                start = mid-1;
            }
        }
        return -1;       
    }
    public static void main(String[] args) {
        // Program for binary search 
        int arr[]={10,20,30,40,45,50,60,70,80,90};
        int key = 50;
        //int index = BinarySearch(arr,key);
        System.out.println("the key is found : "+BinarySearch(arr, key));
    }
}