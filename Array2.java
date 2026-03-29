public class Array2 {

    // Array are call by reference always

    public static void changeable(int arr[], int pri)
    {
        pri=pri+1;
        
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=arr[i]+1;
        }
    }
    public static void main(String[] args) {
        int arr[]={11,22,33,44};
        int pri = 10;
        System.out.println("value of pri is : "+pri);

        changeable(arr,pri);
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
