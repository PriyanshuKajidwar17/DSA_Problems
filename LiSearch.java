public class LiSearch {
    
    // Linear Search Method
    public static int search_priyanshu(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i; // return index directly
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int arr[] = {10, 2, 4, 1, 20};
        int key = 11;

        int index = search_priyanshu(arr, key);

        if (index != -1) {
            System.out.println("The element " + key + " is found at position: " + (index + 1));
        } else {
            System.out.println("Element " + key + " is not found in the array.");
        }
    }
}
