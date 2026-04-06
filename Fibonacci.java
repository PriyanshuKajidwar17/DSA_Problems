public class Fibonacci {
    public static int fibo(int n){
        if(n==0||n==1)
        return n;

        int fibonm1= fibo(n-1);
        int fibinm2= fibo(n-2);
        return fibonm1+fibinm2;

        //or 
        //return fibo(n-1)+fibo(n-2); T.c => o(n2)
    }
    public static void main(String[] args) {
        int n=10;
        System.out.println("===fibonaci code===");
        //fibo(n);
        for(int i=0;i<n;i++)
        {
            int ch= i;
            System.out.print(fibo(ch)+" ");
        }
    }
}
