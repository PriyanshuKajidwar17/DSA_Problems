public class Palindrom {
    public static void main(String[] args) {
        String str = "oppo";
        String rev="";
        for(int i=str.length()-1;i>=0;i--)
        {
            char ch = str.charAt(i);
            rev+=ch;
        }
        System.out.println("reverse of string is : "+rev);

        if(str.equals(rev))
        {
            System.out.println("its a palindrome String");
        }else{
            System.out.println("not palindrom");
        }

        // StringBuilder sb = new StringBuilder(str);
        // sb.reverse();
        // System.out.println(sb.toString());

    }
}
