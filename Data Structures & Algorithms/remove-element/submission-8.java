class Solution {
    public int removeElement(int[] nums, int val) {
        int size = nums.length;
        int beg = 0;
        int end = size - 1;
        int k = 0;
        if (size == 1) {
            return nums[0] == val ? 0 : 1;
        }
        while (beg <= end) {
            if (nums[beg] == val) {
                if (nums[end] == val) {
                    end--;

                } else {
                    nums[beg] = nums[end];
                    beg++;
                    end--;
                    k++;
                }
            } else {
                beg++;
                k++;
            }
        }
        return k;
    }
}