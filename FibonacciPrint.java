public class FibonacciPrint {
    public static int fibo(int n) {
        if (n == 0 || n==1)
            return n;            
        else
            return fibo(n - 1) + fibo(n - 2);
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonnaci series upto " + n + " term is : ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibo(i) + " ");
        }
    }
}
// op : 0 1 1 2 3 5 8 13 21 34 
