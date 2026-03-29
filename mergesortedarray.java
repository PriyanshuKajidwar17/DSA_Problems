public class mergesortedarray {

    public static void mergesorteda(int num1[],int num2[],int n)
    {
            for(int i=0;i<num1.length-1;i++)
            {
                for(int j=0;j<num2.length-i;j++)
                {
                    if(num2[j]>num2[j+1])
                    {
                        num2[j]=num2[j]+num2[j+1];
                        num2[j+1]=num2[j]-num2[j+1];
                        num2[j]=num2[j]-num2[j+1];
                    }
                }
            }
    }

    public static void main(String[] args) {
        
        int num1[]={1,2,3,0,0,0};
        int num2[]={2,5,6};
        int  n = 0;
        for(int i=num1.length, j=num2.length;i>0 && j>0;i--,j--)
          n = num1.length+num2.length;
        
        
        mergesorteda(num1,num2,n);
        
        System.out.println("length of the arry is : "+n);


        for(int i = 0;i<n;i++)
        {
            //System.out.println(n[i]);
        }
    }
}