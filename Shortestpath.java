public class Shortestpath { // Time complixity is : O(n)->linear time complexity
    public static float function_shortestpath(String s)
    {
        char ch;
        int x=0, y=0;
        for(int i=0;i<s.length();i++)
        {
            ch = s.charAt(i);
            if(ch=='E')
            {
                x++;
            }else if(ch=='W'){
                x--;
            }else if(ch=='S'){
                y++;
            }else{
                y--;
            }
        }
        int X = x*x;
        int Y = y*y;
        return (float)Math.sqrt(X+Y);
    }
    public static void main(String[] args)
    {
        String s = "NSN";
        float result = function_shortestpath(s);
        System.out.println("Shortest Path to reach destination is : "+result);

    }
}
