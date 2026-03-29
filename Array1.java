public class Array1 {
    public static void main(String[] args) {
        int marks[]=new int[50];
        int numbers[]={1,2,3};
        int morenumbers[]={23,45,65};
        String Fruits[]={"Apple","Mango","Chery"};


        //printing this all 

        for(int i=0;i<numbers.length;i++)
        {
            System.out.println("=>"+numbers[i]);
        }

        for(int j = 0 ; j < morenumbers.length ; j++)
        {
            System.out.println("=>"+morenumbers[j]);
        }

        for(int k = 0; k < Fruits.length ; k++)
        {
            System.out.println("=>"+Fruits[k]);
        }
    }
}
