public class msortday {

    // Function to merge num2 into num1 and sort
    public static void mergeSortedArrays(int num1[], int num2[]) {
        int m = 3; // Number of elements in num1 excluding zeros
        int n = num2.length;
        
        // Copy num2 elements to num1 at correct position
        for (int i = 0; i < n; i++) {
            num1[m + i] = num2[i]; // Filling 0s with num2 values
        }

        // Sort the entire num1 array
        java.util.Arrays.sort(num1);
    }

    public static void main(String[] args) {
        int num1[] = {1, 2, 3, 0, 0, 0}; // Larger array with space for num2
        int num2[] = {2, 5, 6}; 

        mergeSortedArrays(num1, num2);

        // Print merged sorted array
        System.out.println("Merged Sorted Array:");
        for (int num : num1) {
            System.out.print(num + " ");
        }
    }
}
