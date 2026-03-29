public class Clearibits {

    public static int ClearIBits(int n , int i)
    {
        int Bitmask = (~0)<<i;
        return n&Bitmask;
    }

    public static void main(String[] args) {
        System.out.println(ClearIBits(15,2));
    }
}