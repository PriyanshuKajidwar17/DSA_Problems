public class FiOcc {
    public static int FirstOccurence(int arr[], int key, int i) {
        if (i == arr.length)
            return -1;

        if (arr[i] == key)
            return i;

        return FirstOccurence(arr, key, i + 1);
    }

    public static int lastOccurence(int arr[],int key, int i)
    {
        if(i==arr.length)
        return -1;

        int isfound = lastOccurence(arr, key, i+1);
        if(isfound==-1 && arr[i] == key)
        {
            return i;

        }
        return isfound;
    }
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8,5,9 };
        int key = 5;
        System.out.println(FirstOccurence(arr, key,0));
        System.out.println(lastOccurence(arr, key, 0));
    }
}
