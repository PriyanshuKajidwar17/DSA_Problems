import java.util.HashMap;

public class Word_cout {
    public static void main(String[] args) {
        String str= "Java is easy and Java is powerfull";
        str= str.trim();
        String words[]=str.split("\\s+");
        int total_word_count=words.length;

        //create hashmap
        HashMap<String,Integer> map= new HashMap<>();
        for(int i=0;i<total_word_count;i++)
        {
            String st = words[i];
            //update 
            map.put(st,map.getOrDefault(st,0)+1);

        }
        //print
        for(String sc : map.keySet())
        {
            System.out.println(sc+" -> "+map.get(sc));
        }
        /* or this :=> 
        for (var entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
            } */
    }
}
