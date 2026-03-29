import java.util.*;
public class Factorial {

    public static int Factorial_Code(int num)
    {

        int fact=1;
        for(int i=num;i>=1;i--)
        {
            fact= fact*i;
        } 

        return fact;

    }

    public static void Binomial_fact(int n, int r)
    {
        int fact_n =  Factorial_Code(n);
        int fact_r = Factorial_Code(r);
        int fact_nmr = Factorial_Code(n-r);

        System.out.println("Coeficient factorial is => ");
        int res =  fact_n / ( fact_r * fact_nmr );
        System.out.print("Solution is : "+ res);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N and R intiger Number \t: ");
        int n = sc.nextInt();
        int r = sc.nextInt();
        Binomial_fact(n,r);
       
    }
}
