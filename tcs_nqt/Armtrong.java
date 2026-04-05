import java.util.*;
public class Armtrong {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int orignal=n;
       int sum=0;
       int count=0;
        int num =n;
       // calculating the length of digits
       while(n!=0)
       {
         n=n/10;
         count++;
       }
       System.out.println(n);
       System.out.println("length : "+count);

       // logic of armstrong 

       while(num>0)
       {
        int rem= num%10;
        sum+=Math.pow(rem,count);
        num/=10;
       }
       System.out.println(sum);
       // armtrong => 153 => 1*1*1+5*5*5+3*3*3=> 153
       if(sum==orignal){
       System.out.println("this is am armstrong number ");
       }else{
        System.out.println("this is not an armstrong number ");
       }
       
    }
}
