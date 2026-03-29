import java.util.*;
public class DtoBinary {
    public static void main(String[] args) {
        int bin=0, rem=0, pow=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Decimal number: ");
        int num = sc.nextInt();
        while(num>0)
        {
            rem = num % 2;
            num = num / 2;
            bin = (int) (bin + rem * Math.pow(10, pow));
            pow++;
            
        }
        System.out.println("Decimal to Binary number is :  "+ bin);
    }
}
