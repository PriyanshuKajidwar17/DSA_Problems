public class ReverseStringwithSpace {
    public static void main(String[] args) {
        String str = "      Hello Gys              im am     aashu          ";
        str= str.trim(); // remove leading and trailling spaces

        String[] words= str.split("\\s+"); // create array of string which extract on the basis of on or more space 

        StringBuilder sb = new StringBuilder();
        for(int i=words.length-1; i>=0;i--)
        {
            sb.append(words[i]).append(" ");
        }
// ====================================================
        System.out.println(sb.toString().trim());
        // Good
        String st= sb.toString().trim();
        String su="";
        // i want reverse word in reversed sentence
        for( int i=st.length()-1;i>=0;i--)
        {
            su+=st.charAt(i); //=> result : olleH syG mi ma uhsaa
            
        }
        System.out.println(su);
        //  now i want to covert string back to its orignal format



    }
}
