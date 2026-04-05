public class Prime_number_range {
    public static void main(String[] args) {
        for(int i=10;i<=100;i++)  // i=>num samaj jaenga easy hai
        {
            boolean is_prime=true;

            for(int j=2;j<i/2;j++)
            {
                if(i%j==0){
                    is_prime=false;
                    break;
                }
            }


            if(is_prime&&i>1){
                System.out.println(i+" ");
            }
        }
    }
}
