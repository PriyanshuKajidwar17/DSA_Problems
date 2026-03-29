import java.util.*;
import java.util.Scanner;
public class Array{
    public static void main(String[] args) {

        // Binary Search take input from the user 
        Scanner sc = new Scanner(System.in);
        System.out.println("How Many element in array : ");
        int n = sc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enter Element in the array : ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("=========");
        System.out.println("Enter key to find in array....");
        int key = sc.nextInt();
       
        Arrays.sort(arr);
        // define the element here 
        int start =0;
        int end=arr.length-1;

        // loop
        System.out.println("=================================");
        System.out.println("your entered array in sorted order : ");
        System.out.println(Arrays.toString(arr));
        

        while(start<=end)
        {
            int mid = (start+end)/2;
            if(arr[mid]==key)
            {
                System.out.println("key found at index : "+mid);
                return;
            }else if(arr[mid]>key){
                end=mid-1;
            }else{
                // arr[mid]<key
                start=mid+1;
            }
        }
        System.out.println("not found ... bro");



        // Scanner sc = new Scanner(System.in);
        // int arr[];
        // for(int i=0;i<arr.length();i++)
        // {
        //     arr[i]=sc.nextInt();
        // }
        
        // System.out.println(java.util.Arrays.toString(arr));
    }
}