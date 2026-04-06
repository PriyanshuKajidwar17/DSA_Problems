import java.util.HashMap;
import java.util.HashSet;

public class DuplicateNum {
   //using  normal 2 loop and 

   //using  hashset if(!set.add(num))   
   public static void main(String[] args) {
    int arr[]={1,2,4,5,1,4,2,5,6,7};
    /* //using  normal 2 loop and 
    for(int i=0;i<arr.length;i++)
    {
        for(int j=i+1;j<arr.length;j++)
        {
            if(arr[i]==arr[j])
            {
                System.out.println("Duplicate : "+arr[i]);
                break;
            }
        }
    }
    */
    // second aproach is to put elemnt to the hashset
    HashSet<Integer> set = new HashSet<>();
    for(int i=0;i<arr.length;i++)
    {
        if(!set.add(arr[i])){
            System.out.println("Duplicate: "+arr[i]);
        }
    }

    
    
    

    
   }
}
