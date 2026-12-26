class Solution {
    /**
     * Approach : Using Array Simulation + Hashing Approach
     *
     * TC : O(n) + O(100) ~ O(n)
     * SC : O(100) ~ O(1)
     */
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] toggle = new boolean[101]; // SC : O(101)
        for (Integer it : bulbs) { // TC : O(n)
            toggle[it] = !toggle[it];
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i < 101; i++) { // TC : O(100)
            if (toggle[i]) {
                result.add(i);
            }
        }
        return result;
    }
}
