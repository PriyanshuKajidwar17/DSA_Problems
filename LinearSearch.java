public class LinearSearch {

    public static int Search_Function(int arr[],int key)
    {
        for(int j=0;j<arr.length;j++)
        {
            if (arr[j]==key) {
                return 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int index = 1;
        int arr[]={10,20,30,40,50,60,70,80,90};
        int key = 400;
        index = Search_Function(arr,key);
        if(index== 1)
        {
            System.out.println("Key is Found on index : ");
        }else{
            System.out.println("Key is not find ");
        }
    }
}
