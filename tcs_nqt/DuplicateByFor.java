public class DuplicateByFor {
    public static void main(String[] args) {
        int arr[]={1,1,2,2,3,4,5,5};

        int i=0;
        for(int j=1;j<arr.length;j++)
        {
            if(arr[i]!=arr[j])
            {
                i++;
                arr[i]=arr[j];
            }
        }
        System.out.println("=print the array======");
        for(int k=0;k<=i;k++)
        {
            System.out.print(arr[k]+" ");
        }
    }
}
