public class Reverse {
    public static String reverse_string(String s)
    {   
        String word[] = s.split(" +");
        StringBuilder sb=new StringBuilder();
        for(int i=word.length-1;i>=0;i--)
        {
            sb.append(word[i]);
            sb.append(" ");
        }

        return sb.toString().trim();
    }
    public static void main(String[] args) {
        String s = " the sky is blue       ";
        System.out.println(reverse_string(s));

    }
}

/*
 * public class Reverse {
    public static String reverse_string(String s) {   
        // Splits the string into words, ignoring multiple spaces
        String word[] = s.trim().split(" +");  

        StringBuilder sb = new StringBuilder();

        // Append words in reverse order
        for (int i = word.length - 1; i >= 0; i--) {
            sb.append(word[i]);
            sb.append(" ");
        }

        // Trim removes the trailing space at the end
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        String s = " the sky is blue       ";
        System.out.println(reverse_string(s));
    }
}

 */