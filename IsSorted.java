public class IsSorted {
    public static void main(String[] args) {
          int arr[]={1,3,4,5};
    boolean IsSort=true;
    for(int i=1;i<arr.length;i++)
    {
        if(arr[i]<arr[i-1])
        {
            IsSort=false;
            break;
        }
    }
    System.out.println("Array is sorted : "+IsSort);
    }
  
}
