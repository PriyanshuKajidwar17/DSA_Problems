import java.util.*;
import java.util.Scanner;
public class TwoD_Array
{
    public static void insertElement(int matrix[][])
    {
        int n=matrix.length;
        int m=matrix[0].length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                Scanner sc = new Scanner(System.in);
                matrix[i][j]=sc.nextInt();
            }
        }

    }
    public static void showElement(int matrix[][])
    {
        System.out.println("Matrix Element is :\n");
         int n=matrix.length;
        int m=matrix[0].length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

    }
    public static boolean search(int matrix[][],int target)
    {
            int n=matrix.length;
        int m=matrix[0].length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(matrix[i][j]==target){
                System.out.print("Element exist in index ("+i+","+j+")");
                return true;}
            }
           
        }
         System.out.println("Element is not exist...");
         return false;
    }
    public static void main(String[] args)
    {
        int matrix[][]=new int[3][3];
        int target = 4;
        insertElement(matrix);
        showElement(matrix);
        search(matrix,target);
    }
}