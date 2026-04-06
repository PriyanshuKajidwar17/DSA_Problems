import java.util.HashMap;

public class CountFreq {
    public static void main(String[] args) {
        //✓ Count Frequency of Elements[Done] 
        int arr[]={1,2,3,4,2,3,5,6,4,3,6,7,8};

        // Intialize a hashmap
        HashMap<Integer,Integer> map = new HashMap<>();

        // for loop to iterate through all the elemnt by the array
        for(int i=0;i<arr.length;i++)
        {
            // update the hashmap
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        // print all the element and there occurence / frequency

        for(var entry : map.entrySet())
        {
            System.out.println(entry.getKey()+" -> "+entry.getValue());
        }

    }
}
