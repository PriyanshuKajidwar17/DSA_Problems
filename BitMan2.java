public class BitMan2 {
    public static int getinth(int n, int i)
    {
        int bitmask = 1<<i;
        if((n&bitmask)==0)
        {
            return 0;
        }else{
            return 1;
        }
    }
    public static int SetithBit(int n, int i)
    {
        int bitmask = 1<<i;
        return n | bitmask;
    }

    public static int ClearithBit(int n, int i)
    {
        int bitmask = ~(1<<i);
        return n&bitmask;
    }

    
    public static void main(String[] args) {
        System.out.println(getinth(10,3));
        System.out.println("==========================");
        System.out.println(SetithBit(10,2));
        System.out.println("==========================");
        System.out.println(ClearithBit(10,2));
        System.out.println("==========================");
        System.out.println(ClearithBit(10,2));

    }
}
