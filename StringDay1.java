import java.util.*;
import java.util.Scanner;
public class StringDay1 {
    public static void main(String[] args) {
        String str = "Priyanshu Kjaidwar";
        System.out.println(str);
        Scanner sc = new Scanner(System.in);
        float balanace;
        System.out.println("Enter balance of your account: ");
        balanace =  sc.nextFloat();
        System.out.println("balance is : "+balanace);
        sc.nextLine();
        String name;
         //name = sc.next();
         //System.out.println("Name of the student is : "+name);
        name = sc.nextLine();
        System.out.println("Name of the student is now : "+name);
        
        System.out.println("Length of this string => ' "+name+" ' is : "+name.length());
    }
}
