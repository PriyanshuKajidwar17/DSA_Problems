public class CountVowelAndCon {
    public static void main(String[] args) {
        String str=" Priy24563an45shu     ";
        str=str.toLowerCase().trim();

        int vowel=0, consunent=0, digit=0;
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                vowel++;
            }else if(ch>'0' && ch<'9'){
                digit++;
            }
            else{
                consunent++;
            }
        }
        System.out.println("Total vowel : "+vowel);
        System.out.println("Total Consunent : "+consunent);
        System.out.println("Total digit : "+digit);
    }
}
