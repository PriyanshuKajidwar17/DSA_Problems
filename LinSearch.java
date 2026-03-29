public class LinSearch{
    public static void main(String[] args)
    {
        // logic of Linear search algorithm
        int arr[] = {12,13,14,15,17,9,3,10};
        int target= 17;
        
       System.out.println(LinearSearch(arr,target));       
    }
    public static int LinearSearch(int arr[], int target){
        for(int i=0;i<arr.length;i++) //=> worst and average case time complexity : O(n)
        {
                if(arr[i]==target){
                   return i;
                   
                }                
        } 
        return -1;
    }
}