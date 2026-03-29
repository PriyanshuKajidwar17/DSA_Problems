public class PrimeRange{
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

    public static void PrimeInRange(int num)
    {
        for(int i=2;i<=num;i++)
        {
            if(Is_prime(i))
            {
                System.out.println(" "+i);
            }
        }
    }
    public static void main(String[] args) {
        PrimeInRange(20);
    }
}