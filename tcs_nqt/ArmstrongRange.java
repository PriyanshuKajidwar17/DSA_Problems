public class ArmstrongRange {
    public static void main(String[] args) {
        for(int i=1;i<=1000;i++)
        {
            int num=i;
            int orignal=i;
            int temp=i;

            int sum=0;
            int count=0;

            // for finding the length
            while(temp>0)
            {
                temp=temp/10;
                count++;
            }

            // business logic 
            while(num>0)
            {
                int rem =num%10;
                sum+=Math.pow(rem, count);
                num=num/10;
            }
            if(sum==orignal)
            {
                System.out.println(orignal);
            }
        }
    }
}
