public class Rec_Sarray {
   public static boolean is_sorted(int arr[], int i)
    {
        if(i==arr.length-1)
        {
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;            
        }

        return is_sorted(arr, i+1);
    }
    public static void main(String args[])
    {
        int arr[]={1,2,3,4,5};
        System.out.println(is_sorted(arr,0));
        boolean a = is_sorted(arr, 0);
        if(a){
            System.out.println("array is in sorted format.. ");
        }else{
            System.out.println("Array is not in sorted format ");
        }

    }
}
