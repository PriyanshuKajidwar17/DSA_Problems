public class FunctionOverloading {

    public static int sum(int a, int b)
    {
        return a+b;
    }
    public static int sum(int a, int b, int c)
    {
        return a+b+c;
    }
    public static void main(String[] args)
    {
        System.out.println("Sum of two number is : "+sum(1,5));
        System.out.println("Sum of three number is : "+sum(2,3,8));
    }
}
