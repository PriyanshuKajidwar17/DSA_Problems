import java.util.*;
public class Remove_space {
    public static void main(String[] args) {
        String str= "        priyanshu  app         bhaut achhe      ho ";
        str=str.trim();
        String words[] = str.split("\\s+");
        // i want to see what inside the words[] array of string
        System.out.println(Arrays.toString(words));
        
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<words.length;i++)
        {
            sb.append(words[i]).append(" ");
        }

        System.out.println(sb.toString().trim());
    }
}
