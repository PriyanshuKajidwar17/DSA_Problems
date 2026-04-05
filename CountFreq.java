import java.util.*;
public class CountFreq {
    public static void main(String[] args) {
        String str="aashuu";
        HashMap<Character,Integer> map = new HashMap<>();

        // loop for traversing the word
        for(int i=0;i<str.length();i++)
        {
            // charter nikalenge 
            char ch = str.charAt(i);

            // update 
            map.put(ch,map.getOrDefault(ch,0)+1);

        }

        // print 
        for(char key : map.keySet())
        {
            System.out.println(key+ " -> "+map.get(key));
        }
    }
}
