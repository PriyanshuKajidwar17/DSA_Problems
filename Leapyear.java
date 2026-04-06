public class Leapyear {
    public static void main(String[] args) {
        int year =2026;
        if((year%4==0 && year%100 != 0 )|| (year%400==0) ){
            System.out.println("leap year it is "+year);
        }else{
            System.out.println("year is not leap "+year);
        }
    }
}
