import java.util.Scanner;
import java.util.*;
public class SumofNat {

    public static int SumofNatural(int n)
    {
        if(n==1)
        return 1;

        
        return n + (SumofNatural(n-1)); 
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any Natural number : ");
        int n = sc.nextInt();

       int sum =  SumofNatural(n);
        System.out.println(" The sum of the natural number is : "+sum);
    }
}
