/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    /**
     * Approach : Using Binary Search Approach
     *
     * TC : O(log(n))
     * SC : O(1)
     */
    public int firstBadVersion(int n) {
        int low = 1;
        int high = n;
        int firstBad = n;
        while (low <= high) { // TC : O(log(n))
            int mid = low + (high - low) / 2;
            if (!isBadVersion(mid)) {
                // try to move towards right
                low = mid + 1;
            } else {
                // try to move towards left
                high = mid - 1;
                firstBad = Math.min(firstBad, mid);
            }
        }
        return firstBad;
    }
}
