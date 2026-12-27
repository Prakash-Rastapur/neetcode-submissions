class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int currentHighest = 0;
        int highest = 0;
        for (int i=0; i<nums.length; i++) {
            if(nums[i] == 0) {
                if (currentHighest > highest) {
                    highest = currentHighest;
                }
                currentHighest = 0;
            } else 
            currentHighest++;
        }
        if(currentHighest != 0 && currentHighest > highest) return currentHighest; 
        return highest;
    }
}