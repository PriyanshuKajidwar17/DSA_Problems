import java.util.Arrays;

public class SecLargest {
    //Find the Second Largest Element [Done]
    public static void main(String[] args) {
        int arr[]={1,2,6,3};

      
        int largest=Integer.MIN_VALUE;
        int seclarg=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        { 

            if(arr[i]>largest)//3>6 no
            {
                seclarg=largest;// 2
                largest=arr[i];//6
            }else if(arr[i]>seclarg && arr[i]!=largest)
            {
                seclarg=arr[i];
            }
            
        }
        System.out.println(seclarg);
    }
}
