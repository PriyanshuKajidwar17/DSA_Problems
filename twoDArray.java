import java.util.*;
public class twoDArray {
    public static void main(String[] args) {
        int matrix[][] = new int[3][3];
        Scanner sc = new Scanner(System.in);
        int flag = 0;
        //input
        System.out.println("Enter the element in matrix : ");
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix.length;j++)
            {
                    matrix[i][j]= sc.nextInt();
            }
        }

        // output
        System.out.println("Matrix Elements are: \n");
        
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix.length;j++)
            {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

        //searching 

        System.out.println("Enter the element for search: ");
        int key = sc.nextInt();

        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix.length;j++)
            {
                if(matrix[i][j]==key)
                {
                    System.out.println("Key is found  : "+matrix[i][j]);
                    flag = 1;
                }
                
            }           
        }
        if(flag!=1){
            System.out.println("Element is not found "+key);
        }
        // max and min solution

        int max_value = Integer.MIN_VALUE;
        int min_value = Integer.MAX_VALUE;

for(int i = 0; i < matrix.length; i++) {
    for(int j = 0; j < matrix[i].length; j++) {  // Corrected loop condition
        if(matrix[i][j] < min_value) {
            min_value = matrix[i][j];
        }
        if(matrix[i][j] > max_value) {  // Corrected logic for maximum value
            max_value = matrix[i][j];
        }
    }           
}  

System.out.println("Greatest Element is : " + max_value);
System.out.println("Smallest Element is : " + min_value);

}
}
