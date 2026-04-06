import java.util.*;
public class NqtQue1{
    public static void main(String[] args)
    {
        /*
        Problem Description 1: Parking Charge Problem
        the charges are calculated as follows 
        
        First 2 hours -> 100rs per hour 
        Next 3 hours -> 50rs per hour
        Beyond 5 hours -> 20rs per hour

        Example : n=16; then cost=?

        (2*100)+(3*50)+(n-5)*20= finalcost
        200+150+(16-5)*20= 
        350+11*20=> 350+220=> 570
        cost=570

        simple logic : cost=0;
        if(n<=2)=> cost=n*100;
        else if(n<=5) => cost=(2*100)+(n-2)*50;
        else=> cost=(2*100)+(3*50)+(n-5)*20;
        */

        Scanner sc= new Scanner(System.in);

        int cost =0;
        try{
            int n= sc.nextInt();

            if(n<0){
                System.out.println("error");
                return ;
            }
        if(n<=2)
        {
            cost=n*100;
        }else if(n<=5){
            cost=(2*100)+(n-2)*50;
        }else {
            cost=(2*100)+(3*50)+(n-5)*20;
        }
         System.out.println(cost);
    }catch(Exception e)
    {
        System.out.println("error");
    }
    }
}