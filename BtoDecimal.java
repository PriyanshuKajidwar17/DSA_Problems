import java.util.*;
public class BtoDecimal {
    public static void main(String[] args) {
        int LastDigit, tot=0 , pow=0;
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your Binary number : ");
        int num =  sc.nextInt();
        System.out.println("Binary number is : "+num);

        // now i am playing with this number 
        //int p=2;
        while(num>0)
        {
           
            LastDigit =  num %10;
            num = num / 10;
            tot = (int) (tot + LastDigit*Math.pow(2, pow)); 
            pow++;
        }

        System.out.println("Binary to decimal conversioin is :  "+ tot);
        //finding last digit
        //use pakdakar add kar denni hai previos total ke sath 


    }
}
