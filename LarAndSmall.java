import java.util.*;
public class LarAndSmall {

    public static int LarAndSmallest_fuction(int numbers[])
    {
        
        int largest= Integer.MIN_VALUE;
        int smallest= Integer.MAX_VALUE;

        for(int i = 0 ; i<numbers.length;i++)
        {
            if(largest<numbers[i])
            {
                largest=numbers[i];
            }
            if(smallest>numbers[i])
            {
                smallest=numbers[i];
            }
        }
        System.out.println("Smallest is : "+smallest);
        return largest;
    }
    public static void main(String[] args) {
        int numbers[] = {11,23,43,21,2,999,3232,43,0,90};
        System.out.println("Largest Value is : "+LarAndSmallest_fuction(numbers));
        
    }
}
