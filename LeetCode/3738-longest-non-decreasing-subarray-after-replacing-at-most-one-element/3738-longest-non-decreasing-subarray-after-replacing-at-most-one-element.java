class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Calculate left lengths
        left[0] = 1;

        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Step 2: Calculate right lengths
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 3: Find maximum answer
        int ans = 1;

        for (int i = 0; i < n; i++) {

            int l = (i > 0) ? left[i - 1] : 0;
            int r = (i < n - 1) ? right[i + 1] : 0;

            // Replace current element and extend left or right
            ans = Math.max(ans, l + 1);
            ans = Math.max(ans, r + 1);

            // Connect both sides if possible
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans, l + 1 + r);
            }
        }

        return ans;
    }
}