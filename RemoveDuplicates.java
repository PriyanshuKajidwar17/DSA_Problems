import java.util.HashMap;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String str = "aashu";

        HashMap<Character, Integer> map = new HashMap<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // check if already exists
            if (map.getOrDefault(ch, 0) == 0) {
                result.append(ch);   // add to result
            }

            // update frequency
           map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println(result.toString());
        System.out.println(map);
    }
}