public class Reverse_String_word {
    public static void main(String[] args) {
        String str = "Hellow Priyanshu bhai";
        System.out.println("orignal string "+str);
        // remove extra spaces leading and trailling
        str= str.trim();
        //System.out.println(str);

        // splt words (handle multiple spaces)
        String[] st = str.split("\\s+");
        System.out.println("number of words "+st.length); // here its count the number of letter 
        
        StringBuilder sb = new StringBuilder();

        for(int i=st.length-1;i>=0;i--)
        {
            sb.append(st[i]).append(" ");
        }
        System.out.println("Reverse String "+str+" to => " +sb.toString().trim());
    }
}
