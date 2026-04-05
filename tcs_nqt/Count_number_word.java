public class Count_number_word {
    public static void main(String[] args) {
        String str =" Priyanshu is             good boy and     he serving in upcomming future for the      nation jay hind    ";
        str= str.trim(); // for used to remove leading and trailling space 

        // create array of String 
        String words[] = str.split("\\s+");
        System.out.println("Total words count is : "+words.length);
        //System.out.println(words.toString());
        for(int i=0;i<words.length;i++)
        {
            String st= words[i];
            System.out.print(st+" ");
        }
    }
}
