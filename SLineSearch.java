public class SLineSearch {
    public static void main(String[] args)
    {
        String str[] = {"Apple","Banana","Mango","Orange"}; // Home Work
        String target = "Mango";
        System.out.println(SLineSearch(str,target));

    }
    public static int SLineSearch(String str[], String target){
        for(int i=0;i<str.length;i++)
        {
            if(str[i].equals(target))
            {
                return i;
            }
        }
        return -1;
    }
}
