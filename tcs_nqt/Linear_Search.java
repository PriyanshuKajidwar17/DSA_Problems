public class Linear_Search {
    public static int l_search(int arr[],int target)
    {
        //loop
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==target)
            {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[]= {1,2,4,5,3,9,6,8,0};
        int target = 5;
        
        // function call lsearch()
        int res=l_search(arr,target);
        if(res!=-1){
            System.out.println("Target found on the index: "+res);
        }else{
            System.out.println("target is not found ");
        }

    }
}
