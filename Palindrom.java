public class Palindrom{
    
   public static boolean isPalindrome(String s) {
        // code here
        String str = s;
        String rev="";
        for(int i=s.length()-1;i>=0;i--)
        {
            rev=rev+str.charAt(i);
        }
        if(str.toLowerCase().equals(rev.toLowerCase()))
        return true;
        else
        return false;
    
    }
    /*
     * class Solution {
    boolean isPalindrome(String s) {
           // code here
        //String str = s;
        String rev="";
        int left = 0, right = s.length()-1;
        while(left<right)
        {
            if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right)))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
       
    }
}
     */
    public static void main(String[] args) {
        String s = "Levels";
       
        System.out.println(isPalindrome(s));
    }
}