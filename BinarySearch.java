import java.util.Arrays;

public class BinarySearch {

    public static int binarySearch(int arr[], int key) {
        Arrays.sort(arr); // binary search requires sorted array
        int start = 0, end = arr.length - 1;

        while (start <= end) {
            int mid = start+(end-start)/2;//(start + end) / 2;

            if (arr[mid] == key) {
                return mid; // return index (0-based)
            } else if (arr[mid] < key) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1; // not found
    }

    public static void main(String[] args) {
        int elements[] = {40, 70, 79, 89, 90, 110, 438, 1, 2};
        int key = 90;

        int index = binarySearch(elements, key);

        if (index != -1) {
            System.out.println("Element " + key + " found at index: " + (index+1));
        } else {
            System.out.println("Element " + key + " not found in array.");
        }
    }
}
