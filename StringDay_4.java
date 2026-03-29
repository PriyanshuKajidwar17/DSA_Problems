public class StringDay_4 {

    public static String touppercase(String str)
    {
        StringBuilder sb = new StringBuilder("");
        char ch = Character.toUpperCase(str.charAt(0));//capatelizaion of first letter
        sb.append(ch);
        for(int i=1;i<str.length();i++)
        {
            if(str.charAt(i)==' ' && i<str.length()-1)
            {
                
                sb.append(str.charAt(i));// append the space here
                i++;// move to the next character
                sb.append(Character.toUpperCase(str.charAt(i)));// capatelizaion of  next letter
            }else{
                    sb.append(str.charAt(i));//Append the rest of the characters
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        // String str = new String("tony");
        // System.out.println("our string is : "+str);

        String str = "hi, we are priyanshu and dolly";
        String ch=touppercase(str);
        System.out.println(ch);
    }
}
