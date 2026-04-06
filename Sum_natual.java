public class Sum_natual {
    public static int sum_natural_num(int n)
    { 
        // base case 
        if(n==1)
        {
            return n;
        }
       return n+sum_natural_num(n-1);
       
    }
    public static void main(String[] args) {
        int na= 5;
       int res= sum_natural_num(na);
      System.out.println(res);
    }
}
