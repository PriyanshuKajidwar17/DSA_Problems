import java.util.*;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num= sc.nextInt();
        int orignal=num;
        boolean isprime=true;

        if(num<1)
        {
            isprime=false;
        }else{
            for(int i=2;i<num;i++)
            {
                if(num%i==0)
                {
                    isprime=false;
                    break; // used to  immeditly exit from the loop
                }
            }
        }
        if(isprime)
        {
            System.out.println("its a prime number "+orignal);
        }else{
            System.out.println("not prime number");
        }
        
    }
}
