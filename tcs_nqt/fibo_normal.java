public class fibo_normal {
    public static void fibo(int n)
    {
        int a=0;
        int b=1;
        //System.out.print(a+" "+b+" ");
        for(int i=0;i<n;i++) // n-2 if not printing element to below
        {
            System.out.print(a+" ");
            int  c =a+b;
           // System.out.print(c+" ");
            a=b;
            b=c;
        }
    }
    public static void main(String[] args) {
        int n=10;
        fibo(10);
    }
}
