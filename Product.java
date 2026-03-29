import java.util.*;
public class Product {

    public static int product(int a,int b)
    {
        int pro;
        pro=a*b;
        return pro;
    }
   public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.println("ENter any two number Priyashu");
    int a = sc.nextInt();
    int b = sc.nextInt();
    int prod = product(a, b);
    System.out.println("The product of two number is : "+prod);
   } 
}
