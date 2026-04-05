public class Prime_number {
    public static void main(String[] args) {
        // Prime number code in tcs 

        int num =10;
        boolean is_prime=true;
        for(int i=2;i<=num/2;i++) // 25/2  = 12 
        {
            if(num%i==0)
            {
                is_prime=false;
                break;
            }
        }
        if(is_prime && num>1){
            System.out.println("number is prime");
        }else{
            System.out.println("number is not prime");
        }
    }
}
