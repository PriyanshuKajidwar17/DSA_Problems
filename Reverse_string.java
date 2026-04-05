public class Reverse_string {
    public static void main(String[] args) {
        String str = "Hellow Priyanshu bhai"; //output =>iahb uhsnayirP wolleH
      
        System.out.println("type of str is "+str.getClass().getSimpleName());
         
        //String rev = new StringBuilder(str).reverse().toString(); // this is also fine
        StringBuilder sb = new StringBuilder(str);
      //  System.out.println("type of sb is "+sb.getClass().getSimpleName());
        sb.reverse();
        System.out.println(sb.toString());
       
        //sloutionn 1
        System.out.println("===================");
        String result ="";
        for(int i=str.length()-1;i>=0;i--)
        {
            result = result+str.charAt(i);
        }
        System.out.println("Reverse String "+str+" to => "+result);
        
    }
}
