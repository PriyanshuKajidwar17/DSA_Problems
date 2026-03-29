import java.util.Arrays;

public class Array_practice {
    public static void main(String[] args) {
        /*
         * Find the sum of all elements in an array
         * Example:
         * Input: {1, 2, 3}
         * Output: 6
         * 
         * int arr[]={1,2,3,4,5};
         * int sum=0;
         * for(int i=0;i<arr.length;i++){
         * sum +=arr[i];
         * }
         * System.out.println("Sum of array elements is : "+sum);
         */

        /*
         * que=> 2
         * Count the total number of even and odd elements
         * Example:
         * Input: {1, 2, 4, 5}
         * Output:
         * Even = 2
         * Odd = 2
         * 
         * int arr[]={1,2,3,4,5,6,7,8,9,10,11};
         * int even=0;
         * int odd=0;
         * for(int i=0;i<arr.length;i++)
         * {
         * if(arr[i]%2==0)
         * {
         * even++;
         * System.out.println("Even: "+arr[i]);
         * }
         * else{
         * odd++;
         * System.out.println("Odd: "+arr[i]);
         * }
         * }
         * System.out.println("===========Output========");
         * System.out.println("Even: "+even);
         * System.out.println("Odd: "+odd);
         */

        /*
         * Reverse an array
         * Example:
         * Input: {1, 2, 3}
         * Output: {3, 2, 1}
         * 
         * solution : by two pointer approach :
         * start=0;
         * end=arr.length;
         * while(start<end)
         * {
         * swapping
         * start++;
         * end--;
         * }
         * =================== code =================
         * 
         * int arr[]={1,2,3,4,5};
         * int start=0,end=arr.length-1;
         * while(start<end)
         * {
         * //swapping logic
         * int temp = arr[start];
         * arr[start]=arr[end];
         * arr[end]=temp;
         * 
         * start++;
         * end--;
         * 
         * }
         * System.out.println("lets see the result ========> output");
         * for(int i=0;i<arr.length;i++)
         * {
         * System.out.print(arr[i]+" ");
         * }
         */
        /*
         * Search an element in an array (Linear Search)
         * 
         * Example:
         * Array: {10, 20, 30}
         * Search: 20
         * Output: Found at index 1
         * int arr[]={10,20,30,90,40};
         * //Arrays.sort(arr);
         * int target = 90;
         * System.out.println(linear_search(arr,target));
         * 
         * }
         * public static int linear_search(int arr[], int target)
         * {
         * for(int i=0;i<arr.length;i++)
         * {
         * if(arr[i]==target)
         * {
         * return i;
         * }
         * }
         * return -1;
         * }
         * 
         */

        /*
         * Find the second largest element
         * Example:
         * Input: {5, 3, 8, 7}
         * Output: 7
         * 
         * int arr[]={5,3,8,7};
         * Arrays.sort(arr);
         * int len =arr.length;
         * System.out.println("len "+len);
         * int second_largest= arr[arr.length-2];
         * System.out.println(second_largest);
         * 
         */

        // int a[]={20,34,11,34,89,0,76,99,87};
        // if (a.length < 2) return; // Not enough elements
        // int max1,max2;
        // if(a[0]>a[1])
        // {
        // max1=a[0];
        // max2=a[1];
        // }else{
        // max2=a[0];
        // max1=a[1];
        // }

        // for(int i=2;i<a.length;i++)
        // {
        // if(a[i]>max1)
        // {
        // max2=max1;
        // max1=a[i];
        // }
        // else if(a[i]>max2)
        // {
        // max2=a[i];
        // }
        // }
        // System.out.println("second largest element is : "+max2);

        /*
         * 8️⃣ Copy one array into another
         * 
         * Example:
         * Input: {1, 2, 3}
         * Output copied array: {1, 2, 3}
         * 
         * int arr[] = { 1, 2, 3, 4 };
         * int arr1[] = new int[arr.length];
         * for (int i = 0; i < arr.length; i++) {
         * arr1[i] = arr[i];
         * }
         * System.out.println("Printing the element ...... ");
         * for (int j = 0; j < arr1.length; j++) {
         * System.out.print(arr1[j] + " ");
         * }
         */

        /*
         * Count how many times a number appears
         * Example:
         * Array: {1, 2, 1, 3, 1}
         * Count of 1 = 3
         */
        int arr[]={1,2,3,4,5,6,1,1,1,5,4};
        int target=1;
        int ct=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==target)
            {
                ct++;
            }
        }
        System.out.println("the element "+target+" => "+ct);

    }
}
