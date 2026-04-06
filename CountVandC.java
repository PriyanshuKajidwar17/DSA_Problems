public class CountVandC {
    public static void main(String[] args) {
        // Count vowels and consonants
        String str="priyan5678shuAAAAIOssssSSS3456789";
        str=str.toLowerCase();
        int vowel=0;
        int counsunent=0;
        for(int i=0;i<str.length();i++)
        {   
            char ch = str.charAt(i);
            if(ch>='a' && ch<='z'){
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                //System.out.println("v => > "+ch);
                vowel++;
            }else{
                //System.out.println("c->"+ch);
                counsunent++;
            }
         }
        }
        System.out.println("total vowel "+vowel);
        System.out.println("total consunent "+counsunent);
    }
}
