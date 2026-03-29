
   public class FrequencyOfElements {
    public static void main(String[] args) {
        int arr[] = {1, 2, 2, 3, 1};
        int visited[] = new int[arr.length]; 
        int visitedFlag = -1;

        for (int i = 0; i < arr.length; i++) {
            if (visited[i] == visitedFlag)
                continue;

            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = visitedFlag;
                }
            }

            System.out.println(arr[i] + " → " + count + " times");
        }
    }
}
 

