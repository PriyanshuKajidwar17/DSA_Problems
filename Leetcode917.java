public class Leetcode917 {
    public static String reverseonlyletter(String str) {
        char ch[] = str.toCharArray();
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            if (!Character.isLetter(ch[left])) {
                left++;
            }
            else if(!Character.isLetter(ch[right]))
            {
                right--;
            }
            else{
                char temp = ch[left];
                ch[left]=ch[right];
                ch[right]=temp;

                left++;
                right--;
            }
        }

        return new String(ch);
    }

    public static void main(String[] args) {

        // String str = "ab-cd";
        String str = "a-bC-dEf-ghIj";
        String result = reverseonlyletter(str);
        System.out.println(result);

    }
}
