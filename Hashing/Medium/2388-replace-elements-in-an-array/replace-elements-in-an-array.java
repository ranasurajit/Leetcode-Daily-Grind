class Solution {
    /**
     * Approach : Using Hashing Approach
     *
     * TC : O(n) + O(m) ~ O(n + m)
     * SC : O(n)
     */
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> hm = new HashMap<>(); // SC : O(n)
        for (int i = 0; i < nums.length; i++) { // TC : O(n)
            hm.put(nums[i], i);
        }
        for (int[] op : operations) { // TC : O(m)
            int index = hm.remove(op[0]);
            nums[index] = op[1];
            hm.put(op[1], index);
        }
        return nums;
    }
}
