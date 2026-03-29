public class BitMan1{

    public static void OddEven(int x)
    {
        int nums = 1;
        if( (x & nums) == 0)
        {
            System.out.println("its an even  number "+x);
        }else{
               System.out.println("Its an odd number "+x);
        }
    }
    public static void main(String[] args) {
        OddEven(1);
        OddEven(5);
        OddEven(8);
    }
}