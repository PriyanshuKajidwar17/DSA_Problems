public class LarString {
    public static void main(String args[])
    {
        String str[] = {"apple","banana","papaya"};
        String Largest=str[0];
        for(int i=0;i<str.length;i++)
        {
            if(Largest.compareToIgnoreCase(str[i])<0)
            {
                Largest=str[i];
            }
        }
        System.out.println("Largest string is : "+Largest);
    }
}
