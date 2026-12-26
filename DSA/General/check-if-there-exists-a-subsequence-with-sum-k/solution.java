class Solution {
    public boolean checkSubsequenceSum(int[] nums, int k) {
        return helper(nums, k, 0, 0);
    }

    public boolean helper(int[] nums, int k, int index, long currentSum) {
        if (currentSum == k) {
            return true;
        }

        if (index == nums.length) {
            return false;
        }

        // Take current element
        if (helper(nums, k, index + 1, currentSum + nums[index])) {
            return true;
        }

        // Skip current element
        return helper(nums, k, index + 1, currentSum);
    }
}