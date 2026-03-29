import java.util.*;
public class verage {

    public static int Is_Average(int a,int b,int c)
    {
        int avg = (a+b+c)/3;
        return avg;
    }
    public static void main(String[] args) {
        System.out.println("Enter any three number : ");
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        int b= sc.nextInt();
        int c= sc.nextInt();
        System.out.println("Average of three  number is : "+Is_Average(a,b,c));
    }
}
