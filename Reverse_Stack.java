import java.util.Stack;
import java.util.*;
public class Reverse_Stack
{
    public static String reverse(String str)
    {
        Stack<Character> st = new Stack<>();
        int idx =0;
        while(idx<str.length())
        {
            st.push(str.charAt(idx));
            idx++;
        }

        StringBuilder result = new StringBuilder(""); // 
        while (!st.isEmpty()) {
            char ch =st.pop();
            result.append(ch);
        }

        return result.toString();
    }
    public static void main(String args[])
    {
        String stri = "Hello world";
        System.out.println(reverse(stri));
    }
}