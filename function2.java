import java.util.*;
public class function2 {

    public static int sum(int a,int b)
    {
        int sum=a+b;
        System.out.println("Sum of two nummber is : "+sum);
        return sum;
    }
    public static void main(String[] args)
    {
        System.out.println("enter the any two number: \t");
        Scanner sc= new Scanner(System.in);

        int a=sc.nextInt();
        int b=sc.nextInt();

        System.out.println("sum of two number from main function  is : "+sum(a,b));

    }
}
