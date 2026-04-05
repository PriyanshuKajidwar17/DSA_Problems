public class Factorial {
    public static int fact(int n)
    {
        // base 
        if(n==0)
        {
            return 1;
        }
        return n*fact(n-1);
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println("factorial of number "+n+" -> "+fact(n));
    }
}
