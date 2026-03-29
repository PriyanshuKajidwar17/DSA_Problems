public class Problem58{

    //58. Length of Last Word
    public static void main(String[] args)
    {
        String s =" fly me to the      moon ";
        String str = s.trim(); 
        int count=0;
        for(int i=str.length()-1;i>=0;i--)
        {
            if(str.charAt(i)!=' ')
            {
                count++;
            }else{
                break;
            }
            
        }
        //return count;
        //System.out.println("length of last word : "+count);
    }
}