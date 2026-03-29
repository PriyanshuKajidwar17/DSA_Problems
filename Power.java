public class Power {
    public static int pow(int x, int n)
    {
        if(n==0)
        {
            return 1;
        }
        return x*pow(x,n-1);
    }

    public static int optimizedpower(int a, int n)
    {
        if(n==0){
            return 1;
        }
        int halfpower= optimizedpower(a, n/2);
        int halfpowersq = halfpower * halfpower ;

        // n id odd
        if(n%2!=0)
        {
            halfpowersq=a*halfpowersq;
        }
        return halfpowersq;
    }
    public static void main(String[] args)
    {
        int x=2;
        int n = 8;
        System.out.println(pow(x,n));
        System.out.println(optimizedpower(x, n));
    }
}
