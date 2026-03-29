import java.util.*;
public class ArrayByRefe {
    public static int update(int arr[],int nonchangeble)
    {
        nonchangeble=20;
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=arr[i]+1;
        }
        return nonchangeble;
    }
    public static void main(String[] arg){
        int arr[]=new int[5];
        arr[0]=10;
        arr[1]=11;
        arr[2]=12;
        arr[3]=13;
        arr[4]=14;
        int nonchangeble=10;

        update(arr,nonchangeble);
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(" "+arr[i]);
        }
        System.out.println("\nthe nonchangeble element now is : "+nonchangeble);
    }
}
