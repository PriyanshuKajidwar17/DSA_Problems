public class AarrayReverse {

    public static void Reverse(int arr[])
    {
        int i,j=arr.length-1,temp;
        for(i=0;i<j;i++)
        {
            //swapping logic
            // a=a+b;
            // b=a-b;
            // a=a-b;
            //swappnig using two variable
            arr[i]=arr[i]+arr[j];
            arr[j]=arr[i]-arr[j];
            arr[i]=arr[i]-arr[j];
            j--;
            //swapping logic  using three variable
            // temp = arr[i];
            // arr[i] = arr[j];
            // arr[j] = temp;
            // j--;
        }
        
    }
    public static void main(String[] args) {
        int arr[]={10,20,30,50,60};
        Reverse(arr);

        for(int i=0;i<arr.length;i++)
        {
            System.out.print(" "+arr[i]);
        }
    }
}
