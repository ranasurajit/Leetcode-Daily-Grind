class Solution {
    /**
     * Approach : Using Moore's Voting Algorithm Approach
     *
     * TC : O(n)
     * SC : O(1)
     */
    public int majorityElement(int[] nums) {
        int n = nums.length;
        // consider x to be majority element
        int x = nums[0];
        int count = 0;
        for (int num : nums) { // TC : O(n)
            if (num == x) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    // reset count = 1 and set x to current num
                    count = 1;
                    x = num;
                }
            }
        }
        /**
         * chances are that x is now the majority element 
         * but we need to verify if it appears exactly > 
         * n / 2 times in nums
         */
        count = 0;
        for (int num : nums) { // TC : O(n)
            if (x == num) {
                count++;
            }
        }
        return count > n / 2 ? x : -1;
    }
}
