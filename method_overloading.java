public class method_overloading {
    public static void main(String[] args) {
        Adddigits obj1 = new Adddigits();
        System.out.println(obj1.add(2,3));
        System.out.println(obj1.add(3, 7,1));
        System.out.println(obj1.add(2.6, 6.4));
    }    
}
class Adddigits{
    int add(int a, int b)
    {
        return a+b;
    }
    int add(int a, int b, int c)
    {
        return a+b+c;
    }
    double add( double a, double b)
    {
        return a+b;
    }
}
