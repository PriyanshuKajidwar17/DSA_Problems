import java.util.*;
import java.util.Scanner;

public class Strings{
    public static void letterprinting(String Fullname){
    for(int i=0;i<Fullname.length();i++)
    {
        System.out.print(Fullname.charAt(i)+" ");
    }
    }
    public static void main(java.lang.String args[])
    {
        // char str[] = {'a','b','c','d'};
        //String length() function
         java.lang.String str1 = "Priyanshu_is_good_boy";
         System.out.println("length of ' "+str1+" ' is "+str1.length());
        // java.lang.String str2 = new java.lang.String("xyz");

        // System.out.println(str);
        // System.out.println(str1);
        // System.out.println(str2);

        // Scanner sc = new Scanner(System.in);
        // java.lang.String name;
        // java.lang.String name2;
        // System.out.println("Enter 1ast word : ");
        //  name = sc.next();
        //  sc.nextLine();
        //  System.out.println("Enter second part but you can enter whole line also...");
        //  name2 = sc.nextLine();
        //  System.out.println(name);
        //  System.out.println(name2);

        //String concatenation
        String firstname = "Dolly";
        String lastname = "Priyanshu";
        String Fullname = firstname+lastname;
        System.out.println(Fullname+" is this and this is string concatenation ");
        letterprinting(Fullname);


    }
}
/*Explanation:

You've created your own class named String, which hides the standard String class in the current scope.

To use Java’s original String class, you must fully qualify it as java.lang.String.

This tells the compiler: "Hey, I mean the standard Java String, not my own class." 

=======================

other best solution  is that

change the class name from string -> mytest or anything except the String

roblem: Class name conflicts with java.lang.String

In Java, String is a built-in class from the java.lang package, which represents character strings (e.g., "Hello", "World"). When you name your own class String, Java gets confused between your class and the standard Java String class.

💥 As a result:

When you write: String str1 = "Priyanshu_is_good_boy";

The compiler thinks you're referring to your own class String, not the Java String class.

And since your class doesn't have a constructor or behave like Java's built-in String, you get a compilation error like:

*/