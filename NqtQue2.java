import java.util.*;
public class NqtQue2 {
    public static void main(String[] args) {

        /*
        
        Quetion 2:  People in a bollon
        you are give :
        n-> number person;
        weight[] -> array of weights of person
        y -> maximum capacity of bollon

        task :

        select people such that 
        * total weight< y
        * number of people selected is maximum

        * return count

        */
       Scanner sc= new Scanner(System.in);

       int n=sc.nextInt();
       int weight[]= new int[n];

       int y=sc.nextInt();

       for(int i=0;i<n;i++)
       {
             weight[i]=sc.nextInt();
       }

       int sum=0;
       int count=0;
       Arrays.sort(weight);
       // main logic 
       for(int i=0;i<n;i++)
       {
            sum=sum+weight[i];
            if(sum<=y)
            {
                count++;
            }else{
                break;
            }
       }
        System.out.println(count);
    }
}
