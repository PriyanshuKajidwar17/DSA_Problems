import java.util.HashMap;

public class CountDigitInString {
     public static void main(String[] args) {
        String str = "a1b2c1";

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // check if digit // if (Character.isDigit(ch)) 
            if (ch>='0'&& ch<='9') { 
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        // print result
        for (char key : map.keySet()) { 
            System.out.println(key + " -> " + map.get(key));
            
        }
        System.out.println("============just i am checking =========");
        for(var entry  : map.entrySet())
        {
            System.out.println(entry.getKey()+" -> "+entry.getValue());
        }
    }
}
