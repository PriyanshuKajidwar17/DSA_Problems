import java.util.*;
import java.util.Stack;
public class Valid_paranthesis_Stack {
    public static boolean valid_pranthesis(String str){
         Stack<Character> st = new Stack<>();
         for(int i=0;i<str.length();i++)
         {
            char ch = str.charAt(i);

            // valid rule 
            if(ch =='{' || ch =='(' || ch == '[' ){
                st.push(ch);
            }else{
                // closing logic
                if(st.isEmpty())
                {
                    return false;
                }

                if(st.peek()=='{' && ch=='}' 
                    || st.peek()=='(' && ch==')'
                    || st.peek()=='[' && ch==']')
                    {
                        st.pop();
                    }else{
                        return false;
                    }

            }

         }
         if(st.isEmpty()){
            return true;
         }else{
            return false;
         }
         
    }
    public static void main(String[] args) {
        String str = "{[()[]]}";
        System.out.println(valid_pranthesis(str));
    }
}
