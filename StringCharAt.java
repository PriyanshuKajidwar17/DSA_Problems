import java.util.*;;
public class StringCharAt {
    public static void letterprint(String letter) {
        for (int i = 0; i < letter.length(); i++) {
            System.out.print(letter.charAt(i));
        }
    }

    public static void main(String[] args) {
        String fn = "Priyanshu";
        String ln = "Kajidwar";
        String fln = fn + " " + ln; // added space
        letterprint(fln);
    }
}
