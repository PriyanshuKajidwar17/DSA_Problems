public class Prime {
    // public static boolean Is_prime(int a)
    // {
    //     boolean isprime=true;
    //     // if n = 2 then print it's prime
    //     if(a==2)
    //     {
    //         return true;
    //     } 
    //     // if n>2 then 
    //     for(int i=2;i<=a-1;i++)
    //     {
    //         if(a%i==0)
    //         {
    //             isprime = false;
    //             break;
    //         }
    //        // break;
    //     }
    //     return isprime;
    // }

    public static boolean Is_prime(int n)
    {
        //boolean Is_prime=true;
        if(n==2)
        {
            return true;
        }

        for(int i=2;i<=Math.sqrt(n);i++)
        {
            if(n%i==0)
            {
                return false;
                
            }
           
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("the given number is : "+Is_prime(27));
    }
}
