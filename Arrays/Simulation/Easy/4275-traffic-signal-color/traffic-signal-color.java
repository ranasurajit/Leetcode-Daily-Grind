class Solution {
    /**
     * Approach : Using Array Simulation Approach
     *
     * TC : O(1)
     * SC : O(1)
     */
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        }
        return "Invalid";
    }
}
