public class Substring {
    public static void newsubstringlogic(String str, int si, int ei)
    {
        for(int i=si;i<ei;i++)
        {
            System.out.print(str.charAt(i));
        }
    }
    public static void main(String[] args) {
        String str = "Helloworld";
        System.out.println(str.substring(0,4));
        System.out.println(str.substring(5));

        newsubstringlogic(str,1,7);
    }
}
