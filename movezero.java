class Solution {    
    public void moveZeroes(int[] nums) {        
        int lastNonZeroFoundAt = -1;       
        int arrayLength = nums.length;        
        for (int currentIndex = 0; currentIndex < arrayLength; ++currentIndex) {           
            if (nums[currentIndex] != 0) {               
                lastNonZeroFoundAt++;               
                int temp = nums[lastNonZeroFoundAt];
                nums[lastNonZeroFoundAt] = nums[currentIndex];
                nums[currentIndex] = temp;
            }
        }
    }
}