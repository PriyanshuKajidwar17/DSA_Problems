import java.util.HashSet;

public class Remoduplicatefromstringbyhashset {
    public static void main(String[] args) {
        String str="aashuu";
        str=str.trim();

        HashSet<Character> set= new HashSet<>();
        StringBuilder sb = new StringBuilder();

        

        for(int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if(!set.contains(ch))
            {
                sb.append(ch);
                set.add(ch);
            }
        }
        System.out.println(sb.toString());
        System.out.println(set);
    }
}
