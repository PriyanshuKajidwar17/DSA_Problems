public class Pairs_array {
    public static void main(String[] args)
    {
        int arr[] = {2,4,6,8,10};
        int tp=0;
        System.out.println("Possible pairs of given array is : ");
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                System.out.print("( "+arr[i]+" , "+arr[j]+" )");
                tp++; // formula for counting total pairs : tp= n(n-1)/2
            }
            System.out.println();
        }
        System.out.println("TOtal pairs : "+tp);
    }
}
/*PS C:\Alpha\DSA Java> javac Pairs_array.java
PS C:\Alpha\DSA Java> java Pairs_array
Possible pairs of given array is : 
( 2 , 4 )( 2 , 6 )( 2 , 8 )( 2 , 10 )
( 4 , 6 )( 4 , 8 )( 4 , 10 )
( 6 , 8 )( 6 , 10 )
( 8 , 10 ) */
