import java.util.*;
import java.util.Scanner;
public class NPalindrom {
    public static void main(String[] args) {
        //String str = "naman";
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        //String rev ="";
        // time complexity is o(n2)
        // for(int i=str.length()-1;i>=0;i--)
        // {
        //     rev+=str.charAt(i);
        // }

        //time complexity => o(n)
        StringBuilder res = new StringBuilder(str);
        String rev = res.reverse().toString();

        //System.out.println(rev);
        if(rev.equals(str))
         {
            System.out.println("true");
         }else{
            System.out.println("false");
         }
        

    }
}
