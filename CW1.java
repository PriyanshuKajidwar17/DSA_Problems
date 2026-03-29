public class CW1 {

    public static int Khanekichij(String Menu[], String Wish)
    {
        for(int i = 0 ; i<Menu.length; i++)
        {
            if(Menu[i]==Wish)
            {
                return 1;
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
        String Menu[] = {"Dosa","Iddli","kachodi","Jalebi","Balusai","Gulab_Jamun"};
        String Wish = "Jalebes";
        int index = Khanekichij(Menu, Wish);
        if(index == 1)
        {
            System.out.println("Your dish is exist in menu card");
        }else{
            System.out.println("Your Dish is not exist in menu card");
        }
    }
}
