class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        long[] diff = new long[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = (long) nums[i + 1] - nums[i];
        }

        int[] left = new int[n - 1];
        int[] right = new int[n - 1];

        // Equal differences ending at i
        left[0] = 1;

        for (int i = 1; i < n - 1; i++) {
            left[i] = diff[i] == diff[i - 1]
                    ? left[i - 1] + 1 : 1;
        }

        // Equal differences starting at i
        right[n - 2] = 1;

        for (int i = n - 3; i >= 0; i--) {
            right[i] = diff[i] == diff[i + 1]
                    ? right[i + 1] + 1 : 1;
        }

        int ans = 2;

        // Case 1: Existing arithmetic subarray
        for (int i = 0; i < n - 1; i++) {
            ans = Math.max(ans, left[i] + 1);
        }

        // Case 2: Extend an existing run by replacing
        // one endpoint of the selected subarray
        for (int i = 0; i < n - 1; i++) {

            if (i < n - 2) {
                ans = Math.max(ans, left[i] + 2);
            }

            if (i > 0) {
                ans = Math.max(ans, right[i] + 2);
            }
        }

        // Case 3: Replace an internal element
        for (int k = 1; k < n - 1; k++) {

            long d = (long) nums[k + 1] - nums[k - 1];

            // Replacement must be an integer
            if (d % 2 != 0) continue;

            d /= 2;

            int l = 0;
            int r = 0;

            // Extend left
            if (k >= 2 && diff[k - 2] == d) {
                l = left[k - 2];
            }

            // Extend right
            if (k + 1 < n - 1 && diff[k + 1] == d) {
                r = right[k + 1];
            }

            ans = Math.max(ans, l + 3 + r);
        }

        return Math.min(ans, n);
    }
}